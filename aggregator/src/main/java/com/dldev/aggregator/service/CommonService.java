package com.dldev.aggregator.service;

import com.dldev.aggregator.entity.*;
import com.dldev.aggregator.util.AirportCityMapper;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
@RequiredArgsConstructor
public class CommonService {
    
    private final RestTemplate restTemplate;
    private static final Logger log = LoggerFactory.getLogger(CommonService.class);
    
    @Value("${services.tickets.url}")
    private String ticketsUrl;
    
    @Value("${services.employees.url}")
    private String employeesUrl;
    
    @Value("${services.weather.url}")
    private String weatherUrl;
    
    public List<CombinedJSON> getCombinedTable() {
        
        // === Шаг 1: Получаем данные из всех сервисов ===
        List<FlightJsonDTO> flights = getFlights();
        List<Employee> employees = getEmployees();
        List<WeatherResult> weatherList = getWeather();
        
        log.info("Получено: {} рейсов, {} сотрудников, {} записей погоды",
                flights.size(), employees.size(), weatherList.size());
        
        // === Шаг 2: Создаём мапу для поиска погоды по городу (БЕЗ STREAM) ===
        Map<String, WeatherResult> weatherByCity = new HashMap<>();
        
        for (int i = 0; i < weatherList.size(); i++) {
            WeatherResult weather = weatherList.get(i);
            String cityName = weather.getCityName();
            
            // Если такого города ещё нет в мапе — добавляем
            if (!weatherByCity.containsKey(cityName)) {
                weatherByCity.put(cityName, weather);
            }
            // Если дубликат — пропускаем (берём первый, как в оригинале)
        }
        
        // === Шаг 3: Объединяем данные (основная сущность — рейсы) ===
        List<CombinedJSON> result = new ArrayList<>();
        
        for (int i = 0; i < flights.size(); i++) {
            FlightJsonDTO flight = flights.get(i);
            
            // 🔗 Связь: рейс → погода (по аэропорту → городу)
            String airportCode = flight.getArrivalAirportCode();
            String cityName = AirportCityMapper.getCityNameByAirportCode(airportCode);
            
            WeatherResult weather = null;
            if (cityName != null && weatherByCity.containsKey(cityName)) {
                weather = weatherByCity.get(cityName);
            }
            
            // 👥 Сотрудник: берём по индексу (циклически)
            Employee employee = null;
            if (!employees.isEmpty()) {
                int employeeIndex = i % employees.size();  // Циклический индекс
                employee = employees.get(employeeIndex);
            }
            
            // === Создаём объединённую строку ===
            CombinedJSON row = new CombinedJSON();
            
            // Данные из Weather
            if (weather != null) {
                row.setCityName(weather.getCityName());
                row.setWindSpeed(weather.getWind_speed());
                row.setMinTemp(weather.getMin_temp());
                row.setMaxTemp(weather.getMax_temp());
            }
            
            // Данные из Flight
            row.setFlightNo(flight.getFlightNo());
            row.setDepartureDate(flight.getDepartureDate());
            row.setArrivalDate(flight.getArrivalDate());
            row.setAvailableSeats(flight.getAvailableSeats());
            
            
            // Данные из Employee
            if (employee != null) {
                row.setEmployeeId(employee.getId());
                row.setEmployeeName(employee.getName());
                row.setEmployeeSurname(employee.getSurname());
                row.setDepartment(employee.getDepartment());
                row.setSalary(employee.getSalary());
            }
            
            // Добавляем строку в результат
            result.add(row);
        }
        
        log.info("✅ Сформировано {} строк объединённой таблицы", result.size());
        return result;
    }
    
    // этот метод объединяет 3 ПОЛНЫЕ сущности, он мне не нужен, слишком большая таблица
    public Map<String, Object> getCombinedLists() {
        Map<String, Object> result = new HashMap<>();
        
        result.put("flights", getFlights());
        result.put("employees", getEmployees());
        result.put("weather", getWeather());
        result.put("totalCount",
                getFlights().size() +
                        getEmployees().size() +
                        getWeather().size()
        );
        
        return result;
    }
    
    
    // здесь просто методы для вытаскивания сущностей, 3 штуки
    private List<FlightJsonDTO> getFlights() {
        try {
            FlightJsonDTO[] flights = restTemplate.getForObject(
                    ticketsUrl, FlightJsonDTO[].class);
            log.info("Получено {} рейсов", flights != null ? flights.length :0);
            return flights != null ? Arrays.asList(flights) : List.of();
        } catch (Exception e) {
            log.error("Ошибка получения рейсов с URL {}: {}", ticketsUrl, e.getMessage(), e);
            return List.of();
        }
    }
    
    private List<Employee> getEmployees() {
        try {
            Employee[] employees = restTemplate.getForObject(
                    employeesUrl, Employee[].class);
            return employees != null ? Arrays.asList(employees) : List.of();
        } catch (Exception e) {
            return List.of();
        }
    }
    
    private List<WeatherResult> getWeather() {
        try {
            WeatherResult[] weather = restTemplate.getForObject(
                    weatherUrl, WeatherResult[].class);
            return weather != null ? Arrays.asList(weather) : List.of();
        } catch (Exception e) {
            return List.of();
        }
    }
    
}


