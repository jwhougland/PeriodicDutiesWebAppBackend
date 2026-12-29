package com.pr.app.models;

import jakarta.persistence.Access;
import jakarta.persistence.AccessType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.Objects;

/**
 * Defines the data associated with a duty frequency enum entity in the DB.
 */
@Entity
@Table(name="DutyFrequencyEnum", schema="dbo")
@Access(AccessType.FIELD)
public class DutyFrequencyEnum {

    /**
     * The unique identifier for a duty frequency enum entity
     */
    @Id
    @Column(name="FrequencyEnum")
    private Integer frequencyEnum;

    /**
     * Description for a duty frequency enum entity
     */
    @Column(name="FrequencyDescription", nullable = false)
    private String frequencyDescription;

    /**
     * Default constructor for creating a duty frequency enum entity
     */
    public DutyFrequencyEnum() {
        // No processing required
    }

    /**
     * Parameterized constructor for creating a duty frequency enum entity
     * @param frequencyEnum         Unique identifier for a duty frequency enum entity
     * @param frequencyDescription  Description for a duty frequency enum entity
     */
    public DutyFrequencyEnum(int frequencyEnum, String frequencyDescription) {
        this.frequencyEnum = frequencyEnum;
        this.frequencyDescription = frequencyDescription;
    }

    public Integer getFrequencyEnum() {
        return frequencyEnum;
    }

    public void setFrequencyEnum(Integer frequencyEnum) {
        this.frequencyEnum = frequencyEnum;
    }

    public String getFrequencyDescription() {
        return frequencyDescription;
    }

    public void setFrequencyDescription(String frequencyDescription) {
        this.frequencyDescription = frequencyDescription;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        DutyFrequencyEnum that = (DutyFrequencyEnum) o;
        return Objects.equals(frequencyEnum, that.frequencyEnum) && Objects.equals(frequencyDescription, that.frequencyDescription);
    }

    @Override
    public int hashCode() {
        return Objects.hash(frequencyEnum, frequencyDescription);
    }

    @Override
    public String toString() {
        return "DutyFrequencyEnum{" +
                "frequencyEnum=" + frequencyEnum +
                ", frequencyDescription='" + frequencyDescription + '\'' +
                '}';
    }
}
