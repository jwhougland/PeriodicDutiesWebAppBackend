package com.pr.app.services;

import com.pr.app.models.Duty;
import com.pr.app.models.DutyFrequencyEnum;
import com.pr.app.models.DutyResponse;
import com.pr.app.models.DutyTypeEnum;
import com.pr.app.repositories.DutyFrequencyEnumRepository;
import com.pr.app.repositories.DutyRepository;
import com.pr.app.repositories.DutyTypeEnumRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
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
     * Facilitates reading duty type enum entities from persistent storage
     */
    private final DutyTypeEnumRepository dutyTypeEnumRepository;

    /**
     * Facilitates CRUD-type operations on duty entities in persistent storage
     */
    private final DutyRepository dutyRepository;

    /**
     * Creates a fully initialized periodic duty service using the given data
     *
     * @param dutyFrequencyEnumRepository Facilitates reading duty frequency enum entities from persistent storage
     * @param dutyTypeEnumRepository      Facilitates reading duty type enum entities from persistent storage
     * @param dutyRepository              Facilitates CRUD-type operations on duty entities in persistent storage
     */
    public PeriodicDutyService(DutyFrequencyEnumRepository dutyFrequencyEnumRepository,
                               DutyTypeEnumRepository dutyTypeEnumRepository,
                               DutyRepository dutyRepository) {

        this.dutyFrequencyEnumRepository = dutyFrequencyEnumRepository;
        this.dutyTypeEnumRepository = dutyTypeEnumRepository;
        this.dutyRepository = dutyRepository;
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

    /**
     * Responsible for getting a collection of duty type (enum, description) pairs,
     * in ascending order based on the enum value.
     */
    public List<DutyTypeEnum> getAllDutyTypeEnums() {

        List<DutyTypeEnum> allDutyTypeEnums = dutyTypeEnumRepository.findAll();
        allDutyTypeEnums.sort(Comparator.comparing(DutyTypeEnum::getTypeEnum));
        return allDutyTypeEnums;
    }

    /**
     * Responsible for getting a collection of duty response models based on the given data.
     *
     * @param typeEnum Specifies the type of duty responses needed.
     */
    public List<DutyResponse> getAllDutiesByType(int typeEnum) {

        // Initialize the collection of duty responses that will be returned
        List<DutyResponse> dutyResponses = new ArrayList<>();

        // Query persistent storage for all duty entities
        List<Duty> allDutyEntities = dutyRepository.findAll();

        // Do an in-memory query for duty entities whose type enum matches the given type enum
        List<Duty> filteredDutyEntitiesByType = allDutyEntities
                .stream()
                .filter(de -> de.getTypeEnum().equals(typeEnum))
                .toList();

        // Query for the duty frequency (enum, description) pairs
        List<DutyFrequencyEnum> dutyFrequencyEnums = getAllDutyFrequencyEnums();

        // Query for the duty type (enum, description) pairs
        List<DutyTypeEnum> dutyTypeEnums = getAllDutyTypeEnums();

        // Iterate through the filtered duty entities
        for (Duty filteredDutyEntity : filteredDutyEntitiesByType) {

            // Create a duty response based on the duty entity and add it to the collection of responses
            dutyResponses.add(new DutyResponse(filteredDutyEntity, dutyFrequencyEnums, dutyTypeEnums));
        }

        // Return the collection of duty responses
        return dutyResponses;
    }
}
