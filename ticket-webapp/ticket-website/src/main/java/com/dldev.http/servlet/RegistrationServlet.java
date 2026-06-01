package com.dldev.http.servlet;

import com.dldev.http.dto.CreateUserDto;
import com.dldev.http.exception.ValidationException;
import com.dldev.http.service.UserService;
import com.dldev.http.util.JspHelper;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/registration")
public class RegistrationServlet extends HttpServlet {
    
    private static final UserService userService = UserService.getInstance();
    
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("roles", List.of("USER", "ADMIN"));
        req.setAttribute("genders", List.of("MALE", "FEMALE"));
        req.getRequestDispatcher(JspHelper.getPath("registration")).forward(req, resp);
    }
    
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        
        try {
            CreateUserDto userDto = CreateUserDto.builder()
                    .name(req.getParameter("name"))
                    .birthday(req.getParameter("birthday"))
                    .email(req.getParameter("email"))
                    .password(req.getParameter("password"))
                    .role(req.getParameter("role"))
                    .gender(req.getParameter("gender"))
                    .build();
            
            System.out.println("Попытка создать пользователя: " + userDto.getEmail());
            
            userService.create(userDto);
            
            System.out.println("Успешно создан. Редирект на /login");
            resp.sendRedirect("/login");
            
        } catch (Exception e) {
            // ЛОВИМ ВСЁ!
            e.printStackTrace();
            resp.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Ошибка при регистрации");
        }
    }
}
