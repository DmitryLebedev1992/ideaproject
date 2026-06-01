package com.dldev.http.service;

import com.dldev.http.dao.FlightDao;
import com.dldev.http.dto.FlightDTO;
import com.dldev.http.dto.FlightFullDTO;
import com.dldev.http.entity.Flight;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class FlightService {
    
    private static final FlightService INSTANCE = new FlightService();
    private static final FlightDao flightDao = FlightDao.getInstance();
    
    private FlightService(){
    
    }
    
    public static FlightService getInstance(){
        return INSTANCE;
    }
    
    //поиск всех полетов
    public List<FlightDTO> findAll(){
    return flightDao.findAll().stream()
            .map(
                    flight -> FlightDTO.builder()
                            .id(flight.getId())
                            .description(
                                    """
                                            %s - %s - %s
                                            """.formatted(
                                                    flight.getDepartureAirportCode(),
                                            flight.getArrivalAirportCode(),
                                            flight.getStatus()
                                            )
                            )
                            .build()
            )
            .collect(Collectors.toList());
    }
    
    //поиск полета по номеру рейса
    public List<FlightDTO> findByFlightNo(String flightNo) {
        return flightDao.findByFlightNo(flightNo).stream().map(
                flight -> FlightDTO.builder()
                        .id(flight.getId())
                        .description(
                                """
                              %s!%s!%s!%s!%s!%s!%s
                                """.formatted(
                                        flight.getFlightNo(),
                                        flight.getDepartureDate().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")),
                                        flight.getDepartureAirportCode(),
                                        flight.getArrivalDate().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")),
                                        flight.getArrivalAirportCode(),
                                        flight.getAircraftId(),
                                        flight.getStatus()
                                )
                        )
                        .build()
        ).collect(Collectors.toList());
    }
    
    //поиск полетов по статусу
    public List<FlightFullDTO> findByStatus(String status){
        return flightDao.findByStatus(status).stream().map(
                flight -> new FlightFullDTO(
                        flight.getId(),
                        flight.getFlightNo(),
                        flight.getDepartureDate().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")),
                        flight.getDepartureAirportCode(),
                        flight.getArrivalDate().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")),
                        flight.getArrivalAirportCode(),
                        flight.getAircraftId(),
                        flight.getStatus()
                )
        )
                .collect(Collectors.toList());
    }
    
    //поиск полета по ID
    public Optional<FlightFullDTO> findFlightByIdService(Long id){
       return flightDao.findById(id)
                .map(
                        flight -> new FlightFullDTO(
                                flight.getId(),
                                flight.getFlightNo(),
                                flight.getDepartureDate().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")),
                                flight.getDepartureAirportCode(),
                                flight.getArrivalDate().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")),
                                flight.getArrivalAirportCode(),
                                flight.getAircraftId(),
                                flight.getStatus()
                        )
                );
    }
}
