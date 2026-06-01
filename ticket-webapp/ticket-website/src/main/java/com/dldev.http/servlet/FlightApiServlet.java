package com.dldev.http.servlet;

import com.dldev.http.dao.SeatDAO;
import com.dldev.http.dto.FlightFullDTO;
import com.dldev.http.dto.FlightJsonDTO;
import com.dldev.http.service.FlightService;
import com.dldev.http.service.TicketService;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

@WebServlet("/api/flights")
public class FlightApiServlet extends HttpServlet {
    
    private static final ObjectMapper maper = new ObjectMapper();
    
    public static final SeatDAO seatdao = SeatDAO.getInstance();
    private static final FlightService flightservice = FlightService.getInstance();
    private static final TicketService ticketservice = TicketService.getInstance();
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        
        resp.setContentType("application/json");
//        resp.setCharacterEncoding("UTF-8");
        
        List<FlightFullDTO> expectedFlights = flightservice.findByStatus("EXPECTED");
        
        List<FlightJsonDTO> result = new ArrayList<>();
        
        for(FlightFullDTO flight : expectedFlights){
            Long flightId = flight.getId();
            Long aircraftId = Long.valueOf(flight.getAircraftId());
            
            List<String> seatNoByAircraftId = seatdao.findSeatNoByAircraftId(aircraftId);
            List<String> bookedSeatsByFlightId = ticketservice.findBookedSeatsByFlightId(flightId);
            
            List<String> availableSeats = seatNoByAircraftId.stream()
                    .filter(seatNumber -> !bookedSeatsByFlightId.contains(seatNumber))
                    .collect(Collectors.toList());
            
            FlightJsonDTO flightJsonDTO = new FlightJsonDTO();
            flightJsonDTO.setId(flight.getId());
            flightJsonDTO.setFlightNo(flight.getFlightNo());
            flightJsonDTO.setDepartureDate(flight.getDepartureDate());
            flightJsonDTO.setArrivalDate(flight.getArrivalDate());
            flightJsonDTO.setArrivalAirportCode(flight.getArrivalAirportCode());
            flightJsonDTO.setAircraftId(Integer.valueOf(flight.getAircraftId()));
            flightJsonDTO.setStatus(flight.getStatus());
            flightJsonDTO.setAvailableSeats(availableSeats);
            
            result.add(flightJsonDTO);
            
        }
        
        maper.writeValue(resp.getWriter(), result);
        
    }
}
