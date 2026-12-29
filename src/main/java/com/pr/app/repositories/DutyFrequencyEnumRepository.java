package com.pr.app.repositories;

import com.pr.app.models.DutyFrequencyEnum;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Responsible for facilitating read operations on the DutyFrequencyEnum table in the DB.
 */
public interface DutyFrequencyEnumRepository extends JpaRepository<DutyFrequencyEnum, Integer> {
}
