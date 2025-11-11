package com.digiskill.service;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.digiskill.entity.Registration;
import com.digiskill.entity.WaitlistEntry;
import com.digiskill.entity.Workshop;
import com.digiskill.repository.RegistrationRepository;
import com.digiskill.repository.WaitlistRepository;
import com.digiskill.repository.WorkshopRepository;

@Service
public class WorkshopService {

    private final WorkshopRepository workshopRepo;
    private final RegistrationRepository regRepo;
    private final WaitlistRepository waitRepo;

    @Autowired
    public WorkshopService(WorkshopRepository workshopRepo,
                           RegistrationRepository regRepo,
                           WaitlistRepository waitRepo) {
        this.workshopRepo = workshopRepo;
        this.regRepo = regRepo;
        this.waitRepo = waitRepo;
    }


    public Workshop getWorkshop(){
        return workshopRepo.findById(1L).orElseThrow();
    }

    @Transactional
    public Map<String,Object> register(String name, String email){
        // Lock the workshop row for safe concurrent modifications
        Workshop w = workshopRepo.findByIdForUpdate(1L)
                      .orElseThrow(() -> new IllegalStateException("Workshop not initialized"));

        if (w.getSeatsLeft() > 0) {
            // create registration
            String regId = "DSA-" + UUID.randomUUID().toString().substring(0,8).toUpperCase();
            Registration r = new Registration();
            r.setId(regId); r.setName(name); r.setEmail(email); r.setTimestamp(Instant.now());
            regRepo.save(r);

            w.setSeatsLeft(w.getSeatsLeft() - 1);
            workshopRepo.save(w);

            Map<String,Object> res = new HashMap<>();
            res.put("status","registered");
            res.put("registrationId", regId);
            res.put("seatsLeft", w.getSeatsLeft());
            return res;
        } else {
            // add to waitlist
            WaitlistEntry e = new WaitlistEntry();
            e.setName(name); e.setEmail(email); e.setTimestamp(Instant.now());
            waitRepo.save(e);

            Map<String,Object> res = new HashMap<>();
            res.put("status","waitlisted");
            res.put("message","Workshop is full. You are added to waitlist.");
            return res;
        }
    }

    public Map<String,Object> getWorkshopData() {
        Workshop w = getWorkshop();
        Map<String,Object> map = new HashMap<>();
        map.put("name", w.getName());
        map.put("startDate", w.getStartDate().toString());
        map.put("durationWeeks", 4);
        map.put("sessionTime", "7:00 PM - 8:30 PM (IST)");
        map.put("platform","Live Online Sessions");
        map.put("seatsLeft", w.getSeatsLeft());
        if (w.getSeatsLeft() > 10) {
            map.put("price", w.getEarlyBirdPrice());
            map.put("priceLabel","Early Bird Price");
        } else if (w.getSeatsLeft() >= 1) {
            map.put("price", w.getStandardPrice());
            map.put("priceLabel","Standard Price");
        } else {
            map.put("price", 0);
            map.put("priceLabel","Sold Out");
        }
        return map;
    }
}

