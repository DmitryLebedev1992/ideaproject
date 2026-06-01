//package com.dldev.service;
//
//import com.dldev.entity.CityTime;
//import com.dldev.entity.TimeApiResponse;
//import lombok.RequiredArgsConstructor;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Service;
//import org.springframework.web.client.RestTemplate;
//
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Map;
//
//@Service
//@RequiredArgsConstructor
//@Slf4j
//public class TimeService {
//
//    private final RestTemplate restTemplate;
//
//    @Value("${timeapi.base.url}")
//    private String baseURL;
//
////    https://www.timeapi.io/api/Time/current/zone?timeZone=Europe/Moscow
//
////    timeapi.base.url=https://www.timeapi.io/api/Time/current/zone
//
////https://www.timeapi.io/api/Time/current/zone?timeZone=Europe/Moscow
//
//    public CityTime getTimeForCity(String cityName, String timeZone){
//
//        try {
//            log.info("Запрос времени для:", cityName, timeZone);
//
//            String url = baseURL + "?timeZone=" + timeZone;
//            TimeApiResponse response = restTemplate.getForObject(url, TimeApiResponse.class);
//
//            if (response == null){
//                log.warn("Пустой ответ для {}", timeZone);
//                return null;
//            }
//
//            return new CityTime(
//                    cityName,
//                    response.getTimeZone(),
//                    response.getTimeWithSeconds(),
//                    response.getDateRu(),
//                    response.getDayOfWeek()
//            );
//
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }
//
//
//    }
//
//    public List<CityTime> getTimeForCities(List<Map.Entry<String, String>> cities){
//
//        List<CityTime> results = new ArrayList<>();
//
//        for (Map.Entry<String, String> city : cities) {
//            CityTime time = getTimeForCity(city.getKey(), city.getValue());
//            if (time != null) {
//                results.add(time);
//            }
//            try { Thread.sleep(100); } catch (InterruptedException ignored) {}
//        }
//
//        return results;
//    }
//
//    public List<Map.Entry<String, String>> parseCitiesConfig(String config) {
//        List<Map.Entry<String, String>> cities = new ArrayList<>();
//
//        if (config == null || config.isBlank()) {
//            cities.add(Map.entry("Москва", "Europe/Moscow"));
//            cities.add(Map.entry("Лондон", "Europe/London"));
//            return cities;
//        }
//
//        for (String pair : config.split(",")) {
//            String[] parts = pair.trim().split("\\|");
//            if (parts.length == 2) {
//                cities.add(Map.entry(parts[0].trim(), parts[1].trim()));
//            }
//        }
//        return cities;
//    }
//
//
//    // я это сделал зря, пока не нужен
////    private String translateDayOfWeek(String dayEnglish){
////        if (dayEnglish == null) return "Неизвестно";
////        return switch (dayEnglish){
////            case "monday" -> "Понедельник";
////            case "tuesday" -> "Вторник";
////            case "wednesday" -> "Среда";
////            case "thursday" -> "Четверг";
////            case "friday" -> "Пятница";
////            case "saturday" -> "Суббота";
////            case "sunday" -> "Воскресенье";
////            default -> dayEnglish;
////        };
////    }
//
//}
