//package com.dldev.entity;
//
//import com.fasterxml.jackson.annotation.JsonProperty;
//import lombok.AllArgsConstructor;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//
//@Data
//@NoArgsConstructor
//@AllArgsConstructor
//public class TimeApiResponse {
//    @JsonProperty("year") private int year;
//
//    @JsonProperty("month") private int month;
//
//    @JsonProperty("day") private int day;
//
//    @JsonProperty("hour") private int hour;
//
//    @JsonProperty("minute") private int minute;
//
//    @JsonProperty("seconds") private int seconds;
//
//    @JsonProperty("milliSeconds") private int milliSeconds;
//
//    @JsonProperty("dateTime") private String dateTime;           // "2026-03-21T16:57:26.6002775"
//
//    @JsonProperty("date") private String date;               // "03/21/2026" (MM/dd/yyyy)
//
//    @JsonProperty("time") private String time;               // "16:57" (HH:mm)
//
//    @JsonProperty("timeZone") private String timeZone;           // "Europe/Moscow"
//
//    @JsonProperty("dayOfWeek") private String dayOfWeek;          // "Saturday"
//
//    @JsonProperty("dstActive") private boolean dstActive; // false/true (летнее время)
//
//    /** Форматированное время с секундами: "16:57:26" */
//    public String getTimeWithSeconds() {
//        return String.format("%02d:%02d:%02d", hour, minute, seconds);
//    }
//
//    /** Дата в русском формате: "21.03.2026" */
//    public String getDateRu() {
//        return String.format("%02d.%02d.%04d", day, month, year);
//    }
//}
