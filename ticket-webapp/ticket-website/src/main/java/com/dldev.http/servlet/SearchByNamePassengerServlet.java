package com.dldev.http.servlet;

import com.dldev.http.dto.TicketFullDTO;
import com.dldev.http.service.TicketService;
import com.dldev.http.util.JspHelper;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/searchByNamePassenger")
public class SearchByNamePassengerServlet extends HttpServlet {
    
    private static final TicketService ticketservice = TicketService.getInstance();
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("name");
        List<TicketFullDTO> results = new ArrayList<>();
        
        
            results = ticketservice.findAllByName(name.trim());
        
        
        req.setAttribute("listbynames", results);
        
        req.getRequestDispatcher(JspHelper.getPath("searchByNamePassenger"))
                .forward(req, resp);
        
    }
}
