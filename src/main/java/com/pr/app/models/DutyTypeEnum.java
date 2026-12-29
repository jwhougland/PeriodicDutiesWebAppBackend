package com.pr.app.models;

import jakarta.persistence.Access;
import jakarta.persistence.AccessType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.Objects;

/**
 * Defines the data associated with a duty type enum entity in the DB.
 */
@Entity
@Table(name="DutyTypeEnum", schema="dbo")
@Access(AccessType.FIELD)
public class DutyTypeEnum {

    /**
     * The unique identifier for a duty type enum entity
     */
    @Id
    @Column(name="TypeEnum")
    private Integer typeEnum;

    /**
     * Description for a duty type enum entity
     */
    @Column(name="TypeDescription")
    private String typeDescription;

    /**
     * Default constructor for creating a duty type enum entity
     */
    public DutyTypeEnum() {
        // No processing required
    }

    /**
     * Parameterized constructor for creating a duty type enum entity
     *
     * @param typeEnum         The unique identifier for a duty type enum entity
     * @param typeDescription  Description for a duty type enum entity
     */
    public DutyTypeEnum(int typeEnum, String typeDescription) {
        this.typeEnum = typeEnum;
        this.typeDescription = typeDescription;
    }

    public Integer getTypeEnum() {
        return typeEnum;
    }

    public void setTypeEnum(Integer typeEnum) {
        this.typeEnum = typeEnum;
    }

    public String getTypeDescription() {
        return typeDescription;
    }

    public void setTypeDescription(String typeDescription) {
        this.typeDescription = typeDescription;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        DutyTypeEnum that = (DutyTypeEnum) o;
        return Objects.equals(typeEnum, that.typeEnum) && Objects.equals(typeDescription, that.typeDescription);
    }

    @Override
    public int hashCode() {
        return Objects.hash(typeEnum, typeDescription);
    }

    @Override
    public String toString() {
        return "DutyTypeEnum{" +
                "typeEnum=" + typeEnum +
                ", typeDescription='" + typeDescription + '\'' +
                '}';
    }
}
