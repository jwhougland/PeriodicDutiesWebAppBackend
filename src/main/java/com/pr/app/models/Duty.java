package com.pr.app.models;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

/**
 * Defines the data associated with a Duty entity in the DB.
 */
@Entity
@Table(name="Duty", schema="dbo")
@Access(AccessType.FIELD)
public class Duty {

    /**
     * Unique identifier for a duty entity.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name="Duty_GUID", updatable = false, nullable = false, columnDefinition = "uniqueidentifier")
    private UUID dutyGuid;

    /**
     * User-entered description for a periodic duty
     */
    @Column(name="DutyDescription", nullable = false)
    private String dutyDescription;

    /**
     * Enumerated value for the type of duty
     */
    @Column(name="TypeEnum", nullable = false)
    private Integer typeEnum;

    /**
     * Enumerated value for the duty frequency
     */
    @Column(name="FrequencyEnum", nullable = false)
    private Integer frequencyEnum;

    /**
     * Date when a duty was last performed
     */
    @Column(name="LastDone", nullable = true)
    private LocalDateTime lastDone;

    /**
     * Date when a duty is next due
     */
    @Column(name="DueNext", nullable = false)
    private LocalDateTime dueNext;

    /**
     * Optional user-entered comments
     */
    @Column(name="Comments", nullable = true)
    private String comments;

    /**
     * Default constructor for creating a duty entity
     */
    public Duty() {
        // No processing required
    }

    /**
     * Parameterized constructor for creating a duty entity with the given data.
     *
     * @param dutyDescription  User-entered description for a periodic duty
     * @param typeEnum         Enumerated value for the type of duty
     * @param frequencyEnum    Enumerated value for the duty frequency
     * @param lastDone         Date when a duty was last performed
     * @param dueNext          Date when a duty is next due
     * @param comments         Optional user-entered comments
     */
    public Duty(String dutyDescription, Integer typeEnum, Integer frequencyEnum,
                LocalDateTime lastDone, LocalDateTime dueNext, String comments) {

        this.dutyDescription = dutyDescription;
        this.typeEnum = typeEnum;
        this.frequencyEnum = frequencyEnum;
        this.lastDone = lastDone;
        this.dueNext = dueNext;
        this.comments = comments;
    }

    public UUID getDutyGuid() {
        return dutyGuid;
    }

    public void setDutyGuid(UUID dutyGuid) {
        this.dutyGuid = dutyGuid;
    }

    public String getDutyDescription() {
        return dutyDescription;
    }

    public void setDutyDescription(String dutyDescription) {
        this.dutyDescription = dutyDescription;
    }

    public Integer getTypeEnum() {
        return typeEnum;
    }

    public void setTypeEnum(Integer typeEnum) {
        this.typeEnum = typeEnum;
    }

    public Integer getFrequencyEnum() {
        return frequencyEnum;
    }

    public void setFrequencyEnum(Integer frequencyEnum) {
        this.frequencyEnum = frequencyEnum;
    }

    public LocalDateTime getLastDone() {
        return lastDone;
    }

    public void setLastDone(LocalDateTime lastDone) {
        this.lastDone = lastDone;
    }

    public LocalDateTime getDueNext() {
        return dueNext;
    }

    public void setDueNext(LocalDateTime dueNext) {
        this.dueNext = dueNext;
    }

    public String getComments() {
        return comments;
    }

    public void setComments(String comments) {
        this.comments = comments;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Duty duty = (Duty) o;
        return Objects.equals(dutyGuid, duty.dutyGuid) && Objects.equals(dutyDescription, duty.dutyDescription) && Objects.equals(typeEnum, duty.typeEnum) && Objects.equals(frequencyEnum, duty.frequencyEnum) && Objects.equals(lastDone, duty.lastDone) && Objects.equals(dueNext, duty.dueNext) && Objects.equals(comments, duty.comments);
    }

    @Override
    public int hashCode() {
        return Objects.hash(dutyGuid, dutyDescription, typeEnum, frequencyEnum, lastDone, dueNext, comments);
    }

    @Override
    public String toString() {
        return "Duty{" +
                "dutyGuid=" + dutyGuid +
                ", dutyDescription='" + dutyDescription + '\'' +
                ", typeEnum=" + typeEnum +
                ", frequencyEnum=" + frequencyEnum +
                ", lastDone=" + lastDone +
                ", dueNext=" + dueNext +
                ", comments='" + comments + '\'' +
                '}';
    }
}
