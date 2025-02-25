package com.logan.diabetics.controller;


import com.logan.diabetics.model.Reading;
import com.logan.diabetics.model.ResponseMessage;
import com.logan.diabetics.service.ReadingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("readings")
@CrossOrigin(origins = "http://localhost:5173", allowedHeaders = "*", allowCredentials = "true")
public class ReadingController {

    @Autowired
    ReadingService readingService;

    @PostMapping("add")
    public ResponseEntity<ResponseMessage> addUserReading(@RequestParam String username, @RequestParam double curReading, @RequestParam String fastingDetail){
        return readingService.addUserReading(username, curReading, fastingDetail);
    }

    @GetMapping("users/{username}/readings")
    public List<Reading> getReadingsByUsername(@PathVariable String username){
        return  readingService.getReadingsByUsername(username);
    }

    @GetMapping("users/{username}/hba1c")
    public Double getHba1c(@PathVariable String username){
        return readingService.calculateHba1c(username);
    }
}
