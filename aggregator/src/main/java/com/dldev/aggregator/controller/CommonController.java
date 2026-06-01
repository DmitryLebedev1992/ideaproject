package com.dldev.aggregator.controller;

import com.dldev.aggregator.entity.CombinedJSON;
import com.dldev.aggregator.service.CommonService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;


import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/")
@RequiredArgsConstructor
public class CommonController {
    
    private final CommonService commonService;
    
    @GetMapping("/commontable")
    public String showDashboard(Model model) {

        // 1. Получаем объединённые данные
        List<CombinedJSON> tableData = commonService.getCombinedTable();

        // 2. Передаём данные в JSP через Model
        model.addAttribute("rows", tableData);
        model.addAttribute("title", "Общая таблица рейсов");
        model.addAttribute("timestamp", java.time.LocalDateTime.now());

        // 3. Возвращаем имя view (без .jsp!)
        // Spring найдёт: /WEB-INF/views/dashboard.jsp
        return "commontable";
    }
    
    /**
     * GET /api/dashboard (оставляем для агрегатора или других сервисов)
     * Возвращает JSON
     */
    @GetMapping("/api/dashboard")
    @ResponseBody  // ← Явно указываем что это JSON
    public Map<String, Object> getDashboardJson() {
        return commonService.getCombinedLists();
    }

}
