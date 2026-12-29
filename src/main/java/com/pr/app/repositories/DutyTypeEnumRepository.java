package com.pr.app.repositories;

import com.pr.app.models.DutyTypeEnum;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Responsible for facilitating read operations on the DutyTypeEnum table in the DB.
 */
public interface DutyTypeEnumRepository extends JpaRepository<DutyTypeEnum, Integer> {
}
