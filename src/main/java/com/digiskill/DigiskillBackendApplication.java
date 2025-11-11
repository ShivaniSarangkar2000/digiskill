package com.digiskill;

import java.time.LocalDate;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.digiskill.repository.WorkshopRepository; // ✅ note lowercase 'repository'
import com.digiskill.entity.Workshop;

@SpringBootApplication(scanBasePackages = "com.digiskill") // ✅ ensures all subpackages are scanned
public class DigiskillBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(DigiskillBackendApplication.class, args);
    }

    @Bean
    CommandLineRunner init(WorkshopRepository wr) {
        return args -> {
            if (!wr.findById(1L).isPresent()) {
                Workshop w = new Workshop();
                w.setName("Digiskill Academy");
                w.setStartDate(LocalDate.of(2025, 11, 15));
                w.setTotalSeats(20);
                w.setSeatsLeft(20);
               
                w.setEarlyBirdPrice(4999);
                w.setStandardPrice(7999);
                wr.save(w);
                System.out.println("✅ Workshop data initialized successfully!");
            } else {
                System.out.println("ℹ️ Workshop data already exists.");
            }
        };
    }
}
