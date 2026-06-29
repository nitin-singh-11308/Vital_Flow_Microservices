package com.VitalFlow.eurekaserviceYoga.controller;

import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/yoga")
public class homeController {
    @GetMapping
    public ResponseEntity<String> yogaServerStatus() {
        return new ResponseEntity<>("Yoga server is Live", HttpStatusCode.valueOf(200));
    }
}
