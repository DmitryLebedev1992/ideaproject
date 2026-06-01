package com.dldev.http.dao;

import com.dldev.http.entity.Seat;
import com.dldev.http.util.ConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class SeatDAO implements Dao<Integer, Seat>{
    // просто объявление класса как Синглтон
    private static final SeatDAO INSTANCE = new SeatDAO();
    private SeatDAO(){
    
    }
    
    public static SeatDAO getInstance(){
        return INSTANCE;
    }
    
    // переменные для SQL запроса
    public static final String FIND_BY_AIRCRAFT_ID_SQL = """
            SELECT seat_no FROM seat WHERE aircraft_id = ?
            """;
    
    // методы из DAO интерфейса
    @Override
    public List<Seat> findAll() {
        return List.of();
    }
    
    @Override
    public Optional<Seat> findById(Integer id) {
        return null;
    }
    
    @Override
    public boolean delete(Integer id) {
        return false;
    }
    
    @Override
    public void update(Seat entity) {
    
    }
    
    @Override
    public Seat save(Seat entity) {
        return null;
    }
    
    //остальные методы не из DAO интерфейса
    
    //найти билеты по aircraftId
    public List<String> findSeatNoByAircraftId(Long aircraftId) {
        try (var connection = ConnectionManager.get();
             var statement = connection.prepareStatement(FIND_BY_AIRCRAFT_ID_SQL)) {
            
            statement.setLong(1, aircraftId);
            var resultSet = statement.executeQuery();
            
            List<String> seatsNo = new ArrayList<>();
            while (resultSet.next()) {
                seatsNo.add(
                        resultSet.getString("seat_no")
                );
            }
            return seatsNo;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    
    
}
