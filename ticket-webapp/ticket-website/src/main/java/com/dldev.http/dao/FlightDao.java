package com.dldev.http.dao;

import com.dldev.http.entity.Flight;
import com.dldev.http.entity.FlightStatus;
import com.dldev.http.util.ConnectionManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class FlightDao implements Dao<Long, Flight> {
    //подготовка к Синглтон
    public static final FlightDao INSTANCE = new FlightDao();
    private FlightDao(){
    
    }
    
    public static FlightDao getInstance(){
        return INSTANCE;
    }
    
    //строки для запросов
    public static final String FIND_ALL = """
            SELECT * FROM flight
            """;
    
    public static final String FIND_BY_FLIGHT_NO = """
            SELECT * FROM flight WHERE flight_no ILIKE ?
            """;
        
    private static final String FIND_BY_STATUS = """
            SELECT * FROM flight WHERE status ILIKE ?
            """;
    
    private static final String FIND_BY_ID = """
            SELECT * FROM flight WHERE id = ?
            """;
    
    //поиск всех полетов из DAO
    @Override
    public List<Flight> findAll() {
        try (
                Connection connection = ConnectionManager.get();
                PreparedStatement preparedStatement = connection.prepareStatement(FIND_ALL);
        ) {
            ResultSet resultSet = preparedStatement.executeQuery();
            List<Flight> flights = new ArrayList<>();
            
            while (resultSet.next()){
                flights.add(buildFlight(resultSet));
            }
            
            return flights;
            
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    
    // поиск полета по id
    @Override
    public Optional<Flight> findById(Long id) {
        try (Connection connection = ConnectionManager.get();
             PreparedStatement preparedStatement = connection.prepareStatement(FIND_BY_ID);
        ) {
            preparedStatement.setLong(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();
            
            Flight flight = null;
            if (resultSet.next()){
            flight = buildFlight(resultSet);
            }
            
            return Optional.ofNullable(flight);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        
        
    }
    
    @Override
    public boolean delete(Long id) {
        return false;
    }
    
    @Override
    public void update(Flight entity) {
    
    }
    
    //поиск билетов по номеру рейса
    public List<Flight> findByFlightNo(String flightNo){
        
        
        try ( Connection connection = ConnectionManager.get();
              PreparedStatement preparedStatement = connection.prepareStatement(FIND_BY_FLIGHT_NO);
        ){
            preparedStatement.setString(1, "%" + flightNo + "%");
            
            ResultSet resultSet = preparedStatement.executeQuery();
            List<Flight> flightsById = new ArrayList<>();
            
            
            while (resultSet.next()){
                flightsById.add(buildFlight(resultSet));
            }
            
            return flightsById;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        
    }
    
    //поиск билетов по статусу
    
    public List<Flight> findByStatus(String status){
        try (
                Connection connection = ConnectionManager.get();
             PreparedStatement preparedStatement = connection.prepareStatement(FIND_BY_STATUS);
        ) {
            preparedStatement.setString(1, "%" + status + "%");
            ResultSet resultSet = preparedStatement.executeQuery();
            List<Flight> flightsbystatus = new ArrayList<>();
            
            while (resultSet.next()){
                flightsbystatus.add(buildFlight(resultSet));
            }
            
            return flightsbystatus;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    
    
    
    @Override
    public Flight save(Flight entity) {
        return null;
    }
    
    
    
    private static final Flight buildFlight(ResultSet resultSet) throws SQLException {
        return new Flight(
                resultSet.getObject("id", Long.class),
                resultSet.getObject("flight_no", String.class),
                resultSet.getObject("departure_date", Timestamp.class).toLocalDateTime(),
                resultSet.getObject("departure_airport_code", String.class),
                resultSet.getObject("arrival_date", Timestamp.class).toLocalDateTime(),
                resultSet.getObject("arrival_airport_code", String.class),
                resultSet.getObject("aircraft_id", Integer.class),
                FlightStatus.valueOf(resultSet.getObject("status", String.class))
        );
    }
    
}
