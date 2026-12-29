package com.pr.app.models;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Objects;

/**
 * Defines the duty related response data provided to the API client(s)
 */
public class DutyResponse extends Duty {

    /**
     * True if a duty is past due, otherwise false
     */
    private boolean isPastDue;

    /**
     * Number of days remaining before a duty is due.
     */
    private int daysRemaining;

    /**
     * Description of the frequency for a duty
     */
    private String frequencyDescription;

    /**
     * Description of the type of duty
     */
    private String typeDescription;

    /**
     * Creates a fully initialized duty response using the given data.
     *
     * @param duty               Duty entity from persistent storage
     * @param dutyFrequencyEnums Collection of duty frequency (enum, description) pairs
     * @param dutyTypeEnums      Collection of duty type (enum, description) pairs
     */
    public DutyResponse(Duty duty, List<DutyFrequencyEnum> dutyFrequencyEnums,
                        List<DutyTypeEnum> dutyTypeEnums) {

        super(duty.getDutyDescription(), duty.getTypeEnum(), duty.getFrequencyEnum(),
                duty.getLastDone(), duty.getDueNext(), duty.getComments());
        setDutyGuid(duty.getDutyGuid());

        determineIfPastDue();
        determineDaysLeft();
        determineFrequencyDescription(dutyFrequencyEnums);
        determineTypeDescription(dutyTypeEnums);
    }

    /**
     * Determines if the duty is past due based on the current date compared to the dueNext field in the base instance.
     * Updates this instance's isPastDue field with the result.
     */
    protected void determineIfPastDue() {
        isPastDue = LocalDateTime.now().isAfter(getDueNext());
    }

    /**
     * Determines the number of days remaining before the due date for a duty.
     * Defaults to zero if the duty is past due.
     */
    protected void determineDaysLeft() {
        daysRemaining = (int)Math.max(0, ChronoUnit.DAYS.between(
                LocalDateTime.now(),
                getDueNext()));
    }

    /**
     * Determines the duty frequency description that is applicable for this response model and updates
     * the dutyFrequencyDescription field.
     *
     * @param dutyFrequencyEnums Collection of duty frequency (enum, description) pairs
     */
    protected void determineFrequencyDescription(List<DutyFrequencyEnum> dutyFrequencyEnums) {

        DutyFrequencyEnum applicableDutyFrequencyEnum = dutyFrequencyEnums
                .stream()
                .filter(dfe -> dfe.getFrequencyEnum().equals(getFrequencyEnum()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Could not locate expected frequency enum"));
        setFrequencyDescription(applicableDutyFrequencyEnum.getFrequencyDescription());
    }

    /**
     * Determines the duty type description that is applicable for this response model and updates
     * the dutyTypeDescription field.
     *
     * @param dutyTypeEnums Collection of duty type (enum, description) pairs
     */
    protected void determineTypeDescription(List<DutyTypeEnum> dutyTypeEnums) {

        DutyTypeEnum applicableDutyTypeEnum = dutyTypeEnums
                .stream()
                .filter(dte -> dte.getTypeEnum().equals(getTypeEnum()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Could not locate expected type enum"));
        setTypeDescription(applicableDutyTypeEnum.getTypeDescription());
    }

    public int getDaysRemaining() {
        return daysRemaining;
    }

    public void setDaysRemaining(int daysRemaining) {
        this.daysRemaining = daysRemaining;
    }

    public boolean isPastDue() {
        return isPastDue;
    }

    public void setPastDue(boolean pastDue) {
        isPastDue = pastDue;
    }

    public String getFrequencyDescription() {
        return frequencyDescription;
    }

    public void setFrequencyDescription(String frequencyDescription) {
        this.frequencyDescription = frequencyDescription;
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
        if (!super.equals(o)) return false;
        DutyResponse that = (DutyResponse) o;
        return isPastDue == that.isPastDue && daysRemaining == that.daysRemaining && Objects.equals(frequencyDescription, that.frequencyDescription) && Objects.equals(typeDescription, that.typeDescription);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), isPastDue, daysRemaining, frequencyDescription, typeDescription);
    }

    @Override
    public String toString() {
        return "DutyResponse{" +
                "isPastDue=" + isPastDue +
                ", daysRemaining=" + daysRemaining +
                ", frequencyDescription='" + frequencyDescription + '\'' +
                ", typeDescription='" + typeDescription + '\'' +
                '}';
    }
}
