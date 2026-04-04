package com.example.demo.controller;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.TrackerRecord;


@RestController
@RequestMapping("/api/calendar")
public class CalendarController {
    
   @GetMapping("/info")
   public Map<String, Object> getCalendarInfo(){
      Map<String, Object> mapInfo =  new HashMap<>();
      LocalDate today = LocalDate.now();

      mapInfo.put("year", today.getYear());
      mapInfo.put("month", today.getMonth().toString());
      mapInfo.put("daysInMonth", today.lengthOfMonth());

      return mapInfo;  
   }
}