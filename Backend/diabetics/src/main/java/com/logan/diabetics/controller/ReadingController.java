package com.logan.diabetics.controller;


import com.logan.diabetics.model.ResponseMessage;
import com.logan.diabetics.service.ReadingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("readings")
public class ReadingController {

    @Autowired
    ReadingService readingService;

    @PostMapping("add")
    public ResponseEntity<ResponseMessage> addUserReading(@RequestParam String username, @RequestParam double curReading, @RequestParam String fastingDetail){
        return readingService.addUserReading(username, curReading, fastingDetail);
    }
}
