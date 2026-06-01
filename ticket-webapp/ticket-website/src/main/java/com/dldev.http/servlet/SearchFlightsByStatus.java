package com.dldev.http.servlet;

import com.dldev.http.dto.FlightFullDTO;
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

@WebServlet("/searchFlightsByStatus")
public class SearchFlightsByStatus extends HttpServlet {

private static final FlightService flightservice = FlightService.getInstance();
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String status = req.getParameter("status");
        List<FlightFullDTO> result;
        
        if (status != null && !status.trim().isEmpty()) {
            result = flightservice.findByStatus(status.trim());
        } else {
            // Если статус не указан, показываем пустой список или все рейсы
            result = Collections.emptyList();
            // Или можно показать сообщение об ошибке:
            // req.setAttribute("error", "Пожалуйста, укажите статус для поиска");
        }
        
        req.setAttribute("listbystatus", result);
        req.getRequestDispatcher(JspHelper.getPath("searchFlightsByStatus")).forward(req, resp);
    }
}
