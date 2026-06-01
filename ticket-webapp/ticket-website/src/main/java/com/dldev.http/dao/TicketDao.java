package com.dldev.http.dao;

import com.dldev.http.entity.Ticket;
import com.dldev.http.util.ConnectionManager;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TicketDao implements Dao<Long, Ticket> {
    //Синглтон
    private static final TicketDao INSTANCE = new TicketDao();
    private TicketDao(){
    
    }
    public static TicketDao getInstance(){
        return INSTANCE;
    }
    
    // строки для запросов
    private static final String FIND_ALL_BY_FLIGHT_ID = """
           SELECT * from ticket WHERE flight_id = ?
            """;
    
    private static final String FIND_ALL_BY_NAME = """
            SELECT * FROM ticket WHERE passenger_name ILIKE ?
            """;
    
    private static final String SAVE_SQL = """
            INSERT INTO ticket (passenger_no, passenger_name, flight_id, seat_no, cost) VALUES (?,?,?,?,?)
                        """;
    
    private static final String FIND_BOOKED_SEATS_SQL = """
            SELECT ticket.seat_no FROM ticket WHERE flight_id = ?
            """;
    
    // поиск всех билетов по ID
    public List<Ticket> findAllByFlightId(Long flightId){
        try (
                Connection connection = ConnectionManager.get();
                PreparedStatement preparedStatement = connection.prepareStatement(FIND_ALL_BY_FLIGHT_ID);
        
        ) {
            preparedStatement.setObject(1, flightId);
            ResultSet resultSet = preparedStatement.executeQuery();
            
            List<Ticket> tickets = new ArrayList<>();
            while (resultSet.next()){
                tickets.add(buildTicket(resultSet));
            }
            
            return tickets;
            
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    
    //поиск билета по имени и фамилии
    public List<Ticket> findAllByName(String name){
        try (
                Connection connection = ConnectionManager.get();
                PreparedStatement preparedStatement = connection.prepareStatement(FIND_ALL_BY_NAME);
                ){
            
            preparedStatement.setString(1, "%" + name + "%");
            ResultSet resultSet = preparedStatement.executeQuery();
            List<Ticket> listByName = new ArrayList<>();
            
            
            while (resultSet.next()){
            listByName.add(buildTicket(resultSet));
            }
            
            return listByName;
            
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
    
    //поиск занятых мест из таблицы Ticket
    public List<String> findBookedSeatsFromTickets(Long flightId){
        try (Connection connection = ConnectionManager.get();
             PreparedStatement preparedStatement = connection.prepareStatement(FIND_BOOKED_SEATS_SQL);
        ) {
            preparedStatement.setLong(1, flightId);
            ResultSet resultSet = preparedStatement.executeQuery();
            
            List<String> bookedSeats = new ArrayList<>();
            
            while (resultSet.next()){
                bookedSeats.add(resultSet.getString("seat_no"));
            }
            
            return bookedSeats;
            
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    
    
    
    @Override
    public List<Ticket> findAll() {
        return List.of();
    }
    
    @Override
    public Optional<Ticket> findById(Long id) {
        return Optional.empty();
    }
    
    @Override
    public boolean delete(Long id) {
        return false;
    }
    
    @Override
    public void update(Ticket entity) {
    
    }
    
    //сохраняю билет в таблицу Ticket с автогененируемым ключом
    @Override
    public Ticket save(Ticket ticket) {
        try (Connection connection = ConnectionManager.get();
             PreparedStatement preparedStatement = connection.prepareStatement(SAVE_SQL, Statement.RETURN_GENERATED_KEYS)
        ) {
            preparedStatement.setString(1, ticket.getPassengerNo());
            preparedStatement.setString(2, ticket.getPassengerName());
            preparedStatement.setLong(3, ticket.getFlightId());
            preparedStatement.setString(4, ticket.getSeatNo());
            preparedStatement.setBigDecimal(5, ticket.getCost());
            
            int executeUpdate = preparedStatement.executeUpdate();
            
            ResultSet generatedKeys = preparedStatement.getGeneratedKeys();
            
            if (generatedKeys.next()){
                ticket.setId(generatedKeys.getLong("id"));
            }
            
            return ticket;
            
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        
    }
    
    // вспомогательный метод для создания билета, используется при ResultSet
    private Ticket buildTicket(ResultSet resultSet) throws SQLException {
        return new Ticket(
                resultSet.getObject("id", Long.class),
                resultSet.getObject("passenger_no", String.class),
                resultSet.getObject("passenger_name", String.class),
                resultSet.getObject("flight_id", Long.class),
                resultSet.getObject("seat_no", String.class),
                resultSet.getObject("cost", BigDecimal.class)
        
        );
        
    }
    
}
