package com.dldev.http.servlet;

import com.dldev.http.dto.FlightDTO;
import com.dldev.http.service.FlightService;
import com.dldev.http.util.JspHelper;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

@WebServlet("/searchByFlightNo")
public class SearchByFlightNoServlet extends HttpServlet {
    
    private static final FlightService flightservice = FlightService.getInstance();
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String flightNo = req.getParameter("flightNo");
        
        List<FlightDTO> results;
        
        if (flightNo != null && !flightNo.trim().isEmpty()) {
            results = flightservice.findByFlightNo(flightNo.trim());
        } else {
            // Если номер рейса не указан, можно показать все или сообщение
            results = Collections.emptyList();
        }
        
        req.setAttribute("flightsByNo", results);
        req.getRequestDispatcher(JspHelper.getPath("searchByFlightNo"))
                .forward(req, resp);
        
    }
}
