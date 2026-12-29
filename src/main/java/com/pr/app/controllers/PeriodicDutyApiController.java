package com.pr.app.controllers;

import com.pr.app.models.DutyFrequencyEnum;
import com.pr.app.models.DutyTypeEnum;
import com.pr.app.services.PeriodicDutyService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Contains the API handler methods for tracking periodic duties.
 */
@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class PeriodicDutyApiController {

    /**
     * Used to perform the business logic of tracking periodic duties.
     */
    private final PeriodicDutyService periodicDutyService;

    /**
     * Creates a fully initialized periodic duty API controller using the given data.
     *
     * @param periodicDutyService Used to perform the business logic of tracking periodic duties.
     */
    public PeriodicDutyApiController(PeriodicDutyService periodicDutyService) {

        this.periodicDutyService = periodicDutyService;
    }

    /**
     * Responsible for getting a collection of duty frequency (enum, description) pairs,
     * in ascending order based on the enum value.
     */
    @GetMapping("/dutyFrequencyEnum")
    public ResponseEntity<List<DutyFrequencyEnum>> getAllDutyFrequencyEnums() {

        return ResponseEntity.ok(periodicDutyService.getAllDutyFrequencyEnums());
    }

    /**
     * Responsible for getting a collection of duty type (enum, description) pairs,
     * in ascending order based on the enum value.
     */
    @GetMapping("/dutyTypeEnum")
    public ResponseEntity<List<DutyTypeEnum>> getAllDutyTypeEnums() {

        return ResponseEntity.ok(periodicDutyService.getAllDutyTypeEnums());
    }
}
