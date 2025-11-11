package com.digiskill.controller;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.digiskill.service.WorkshopService;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api")
public class WorkshopController {
    private final WorkshopService service;
    @Autowired
    public WorkshopController(WorkshopService service){ this.service = service; }

        @GetMapping("/workshop")
        public Map<String, Object> getWorkshopDetails() {
            Map<String, Object> data = new HashMap<>();
            data.put("workshopName", "Digiskill Academy");
            data.put("seatsAvailable", 15);
            data.put("price", 499);
            return data;
        }

        @PostMapping("/register")
        public Map<String, Object> registerUser(@RequestBody Map<String, String> user) {
            String registrationId = UUID.randomUUID().toString();
            Map<String, Object> response = new HashMap<>();
            response.put("message", "Registered successfully");
            response.put("registrationId", registrationId);
            return response;
        }
    }



