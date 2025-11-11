package com.digiskill.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.digiskill.service.WorkshopService;

@RestController
@RequestMapping("/api")
public class WorkshopController {
    private final WorkshopService service;
    @Autowired
    public WorkshopController(WorkshopService service){ this.service = service; }

    @GetMapping("/workshop")
    public ResponseEntity<?> getWorkshop() {
        return ResponseEntity.ok(service.getWorkshopData());
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String,String> body) {
        String name = body.get("name");
        String email = body.get("email");
        if (name == null || email == null) {
            return ResponseEntity.badRequest().body(Map.of("error","name and email required"));
        }
        return ResponseEntity.ok(service.register(name, email));
    }
}

