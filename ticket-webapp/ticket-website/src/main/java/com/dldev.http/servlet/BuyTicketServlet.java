package com.dldev.http.servlet;

import com.dldev.http.dto.FlightFullDTO;
import com.dldev.http.service.FlightService;
import com.dldev.http.util.JspHelper;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet("/buyticket")
public class BuyTicketServlet extends HttpServlet {
    
    private static final FlightService flightservice = FlightService.getInstance();
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        
        List<FlightFullDTO> result = flightservice.findByStatus("EXPECTED");
        
        req.setAttribute("listflightsbystatusexpected", result);
        
        req.getRequestDispatcher(JspHelper.getPath("buyticket")).forward(req, resp);
    }
    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        
        String passengerName = req.getParameter("passengerName");
        String passengerNo = req.getParameter("passengerNo");
        
        HttpSession session = req.getSession();
        session.setAttribute("passengerName", passengerName);
        session.setAttribute("passengerNo", passengerNo);
        
        resp.sendRedirect(req.getContextPath() + "/buyticket");
        
    }
}
