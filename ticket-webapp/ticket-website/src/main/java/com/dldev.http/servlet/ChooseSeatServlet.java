package com.dldev.http.servlet;

import com.dldev.http.dao.SeatDAO;
import com.dldev.http.dao.TicketDao;
import com.dldev.http.dto.FlightFullDTO;
import com.dldev.http.entity.Seat;
import com.dldev.http.entity.Ticket;
import com.dldev.http.service.FlightService;
import com.dldev.http.service.TicketService;
import com.dldev.http.util.JspHelper;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.Enumeration;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@WebServlet("/chooseseat")
public class ChooseSeatServlet extends HttpServlet {
    public static final SeatDAO seatdao = SeatDAO.getInstance();
    private static final FlightService flightservice = FlightService.getInstance();
    private static final TicketService ticketservice = TicketService.getInstance();
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String flightIdParametr = req.getParameter("flightId");
        Long flightId = Long.parseLong(flightIdParametr);
        
        HttpSession session = req.getSession(false);
        String passengerName = (String) session.getAttribute("passengerName");
        String passengerNo = (String) session.getAttribute("passengerNo");
        
        Optional<FlightFullDTO> flightFullDTOOptional = flightservice.findFlightByIdService(flightId);
        
        if (flightFullDTOOptional.isPresent()){
            FlightFullDTO flightFullDTO = flightFullDTOOptional.get();
            Long aircraftId = Long.valueOf(flightFullDTO.getAircraftId());
            
            List<String> seatNoByAircraftId = seatdao.findSeatNoByAircraftId(aircraftId);
            List<String> bookedSeatsByFlightId = ticketservice.findBookedSeatsByFlightId(flightId);
            
            List<String> availableSeats = seatNoByAircraftId.stream()
                    .filter(seatNumber -> !bookedSeatsByFlightId.contains(seatNumber))
                    .collect(Collectors.toList());
            
            req.setAttribute("flight", flightFullDTO);
            req.setAttribute("availableSeats", availableSeats);
            req.setAttribute("passengerName", passengerName);
            req.setAttribute("passengerNo", passengerNo);
        }
        
        
        
        req.getRequestDispatcher(JspHelper.getPath("chooseseat"))
                .forward(req, resp);
    }
    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        String passengerName = (String) session.getAttribute("passengerName");
        String passengerNo = (String) session.getAttribute("passengerNo");
        
        String seatNo = req.getParameter("seatNo");
        
        String flightIdStr = req.getParameter("flightId");
        Long flightId = Long.parseLong(flightIdStr);
        
        Ticket ticket = new Ticket();
        ticket.setPassengerNo(passengerNo);
        ticket.setPassengerName(passengerName);
        ticket.setFlightId(flightId);
        ticket.setSeatNo(seatNo);
        ticket.setCost(new BigDecimal("200.00"));
        
        Ticket savedticket = ticketservice.save(ticket);
        
        
        if (session != null) {
            session.invalidate(); // или session.removeAttribute("...") по отдельности
        }
        
        resp.sendRedirect(req.getContextPath() + "/content");
        
    }
}

