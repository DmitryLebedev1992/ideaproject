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
import java.util.List;

@WebServlet("/content")
public class ContentServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        
        req.getRequestDispatcher(JspHelper.getPath("content"))
                .forward(req, resp);
    }
}

//private static final FlightService flightService = FlightService.getInstance();

//        String flightNo = req.getParameter("flightNo");
//
//        List<FlightDTO> flights;
//
//        if (flightNo != null && !flightNo.trim().isEmpty()){
//            flights = flightService.findByFlightNo(flightNo.trim());
//        } else {
//            flights = flightService.findAll();
//        }
//
//
//        req.setAttribute("flights", flights);