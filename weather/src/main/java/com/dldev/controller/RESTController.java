//package com.dldev.controller;
//
//import com.dldev.entity.CityTime;
//import com.dldev.service.TimeService;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.CrossOrigin;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import java.util.List;
//import java.util.Map;
//
//@RestController
//@RequestMapping("/api")
//@CrossOrigin(origins = "*")
//public class RESTController {
//
//    private final TimeService timeService;
//
//    @Value("${time.cities}")
//    private String citiesConfig;
//
//    public RESTController(TimeService timeService) {
//        this.timeService = timeService;
//    }
//
//    @GetMapping("/time")
//    public List<CityTime> showWorldTime() {
//        List<Map.Entry<String, String>> cities = timeService.parseCitiesConfig(citiesConfig);
//        List<CityTime> timeList = timeService.getTimeForCities(cities);
//
//        return timeList;
//    }
//}
