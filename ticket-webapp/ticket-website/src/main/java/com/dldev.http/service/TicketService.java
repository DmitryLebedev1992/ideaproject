package com.dldev.http.service;

import com.dldev.http.dao.TicketDao;
import com.dldev.http.dto.TicketDTO;
import com.dldev.http.dto.TicketFullDTO;
import com.dldev.http.entity.Ticket;

import java.util.List;
import java.util.stream.Collectors;

public class TicketService {
    private static final TicketService INSTANCE = new TicketService();
    private static final TicketDao ticketDao = TicketDao.getInstance();
    
    private TicketService(){
    
    }
    
    public static TicketService getInstance(){
        return INSTANCE;
    }
    
    public List<TicketDTO> findAllByFlightId(Long flightId){
        return ticketDao.findAllByFlightId(flightId).stream()
                .map(
                        ticket -> new TicketDTO(
                                ticket.getId(),
                                ticket.getFlightId(),
                                ticket.getSeatNo()
                        )
                        
                        
                )
                .collect(Collectors.toList());
    }
    
    public List<TicketFullDTO> findAllByName(String name){
        return ticketDao.findAllByName(name).stream()
                .map(
                        ticket -> new TicketFullDTO(
                                ticket.getId(),
                                ticket.getPassengerNo(),
                                ticket.getPassengerName(),
                                ticket.getFlightId(),
                                ticket.getSeatNo(),
                                ticket.getCost()
                        )
                        
                )
                .collect(Collectors.toList());
    }
    
    public List<String> findBookedSeatsByFlightId(Long flightId){
        return ticketDao.findBookedSeatsFromTickets(flightId);
    }
    
    //по идеи TicketFullDTO, исправить нужно, использую в Service и /chooseseat
    public Ticket save(Ticket ticket) {
        return ticketDao.save(ticket);
    }
    
}
