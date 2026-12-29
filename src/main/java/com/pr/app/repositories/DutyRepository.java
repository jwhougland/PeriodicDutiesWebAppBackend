package com.pr.app.repositories;

import com.pr.app.models.Duty;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

/**
 * Responsible for facilitating CRUD-type operations on the Duty table in the DB.
 */
public interface DutyRepository extends JpaRepository<Duty, UUID> {
}
