//package com.dldev.controller;
//
//import com.dldev.entity.CityTime;
//import com.dldev.service.TimeService;
//import lombok.RequiredArgsConstructor;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//
//import java.util.List;
//import java.util.Map;
//
//@Controller
//@RequestMapping("/time")
//@RequiredArgsConstructor
//public class TimeController {
//
//    private final TimeService timeService;
//
//    @Value("${time.cities}")
//    private String citiesConfig;
//
//    @GetMapping
//    public String showWorldTime(Model model) {
//        List<Map.Entry<String, String>> cities = timeService.parseCitiesConfig(citiesConfig);
//        List<CityTime> timeList = timeService.getTimeForCities(cities);
//
//        model.addAttribute("timeList", timeList);
//        model.addAttribute("lastUpdate", java.time.LocalDateTime.now());
//
//        return "world-time";
//    }
//}
