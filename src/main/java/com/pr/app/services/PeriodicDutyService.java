package com.pr.app.services;

import com.pr.app.models.DutyFrequencyEnum;
import com.pr.app.repositories.DutyFrequencyEnumRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

/**
 * Contains the business logic for tracking periodic duties.
 */
@Service
public class PeriodicDutyService {

    /**
     * Facilitates reading duty frequency enum entities from persistent storage
     */
    private final DutyFrequencyEnumRepository dutyFrequencyEnumRepository;

    /**
     * Creates a fully initialized periodic duty service using the given data
     * @param dutyFrequencyEnumRepository Facilitates reading duty frequency enum entities from persistent storage
     */
    public PeriodicDutyService(DutyFrequencyEnumRepository dutyFrequencyEnumRepository) {
        this.dutyFrequencyEnumRepository = dutyFrequencyEnumRepository;
    }

    /**
     * Responsible for getting a collection of duty frequency (enum, description) pairs,
     * in ascending order based on the enum value.
     */
    public List<DutyFrequencyEnum> getAllDutyFrequencyEnums() {

        List<DutyFrequencyEnum> allDutyFrequencyEnums = dutyFrequencyEnumRepository.findAll();
        allDutyFrequencyEnums.sort(Comparator.comparing(DutyFrequencyEnum::getFrequencyEnum));
        return allDutyFrequencyEnums;
    }
}
