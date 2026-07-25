package com.delivery.entity;

import javax.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "slot")
@IdClass(SlotId.class)
public class Slot {
    @Id
    @Column(name = "staff_phone")
    private String staffPhone;

    @Id
    @Column(name = "slot_date")
    private LocalDate slotDate;

    @Column(name = "availability_start_time")
    private LocalDateTime availabilityStartTime;

    @Column(name = "availability_end_time")
    private LocalDateTime availabilityEndTime;

    @Column(name = "availability_status_title")
    private String availabilityStatusTitle;

    @Column(name = "start_time_plan")
    private LocalDateTime startTimePlan;

    @Column(name = "end_time_plan")
    private LocalDateTime endTimePlan;

    @Column(name = "start_time_fact")
    private LocalDateTime startTimeFact;

    @Column(name = "end_time_fact")
    private LocalDateTime endTimeFact;

    @Column(name = "shift_status_title")
    private String shiftStatusTitle;

    public Slot(String staffPhone, LocalDate slotDate, LocalDateTime availabilityStartTime, LocalDateTime availabilityEndTime, String availabilityStatusTitle, LocalDateTime startTimePlan, LocalDateTime endTimePlan, LocalDateTime startTimeFact, LocalDateTime endTimeFact, String shiftStatusTitle) {
        this.staffPhone = staffPhone;
        this.slotDate = slotDate;
        this.availabilityStartTime = availabilityStartTime;
        this.availabilityEndTime = availabilityEndTime;
        this.availabilityStatusTitle = availabilityStatusTitle;
        this.startTimePlan = startTimePlan;
        this.endTimePlan = endTimePlan;
        this.startTimeFact = startTimeFact;
        this.endTimeFact = endTimeFact;
        this.shiftStatusTitle = shiftStatusTitle;
    }

    public Slot() {

    }

    public String getShiftStatusTitle() {
        return shiftStatusTitle;
    }

    public void setShiftStatusTitle(String shiftStatusTitle) {
        this.shiftStatusTitle = shiftStatusTitle;
    }

    public LocalDateTime getEndTimeFact() {
        return endTimeFact;
    }

    public void setEndTimeFact(LocalDateTime endTimeFact) {
        this.endTimeFact = endTimeFact;
    }

    public LocalDateTime getStartTimeFact() {
        return startTimeFact;
    }

    public void setStartTimeFact(LocalDateTime startTimeFact) {
        this.startTimeFact = startTimeFact;
    }

    public LocalDateTime getEndTimePlan() {
        return endTimePlan;
    }

    public void setEndTimePlan(LocalDateTime endTimePlan) {
        this.endTimePlan = endTimePlan;
    }

    public LocalDateTime getStartTimePlan() {
        return startTimePlan;
    }

    public void setStartTimePlan(LocalDateTime startTimePlan) {
        this.startTimePlan = startTimePlan;
    }

    public String getAvailabilityStatusTitle() {
        return availabilityStatusTitle;
    }

    public void setAvailabilityStatusTitle(String availabilityStatusTitle) {
        this.availabilityStatusTitle = availabilityStatusTitle;
    }

    public LocalDateTime getAvailabilityEndTime() {
        return availabilityEndTime;
    }

    public void setAvailabilityEndTime(LocalDateTime availabilityEndTime) {
        this.availabilityEndTime = availabilityEndTime;
    }

    public LocalDateTime getAvailabilityStartTime() {
        return availabilityStartTime;
    }

    public void setAvailabilityStartTime(LocalDateTime availabilityStartTime) {
        this.availabilityStartTime = availabilityStartTime;
    }

    public LocalDate getSlotDate() {
        return slotDate;
    }

    public void setSlotDate(LocalDate slotDate) {
        this.slotDate = slotDate;
    }

    public String getStaffPhone() {
        return staffPhone;
    }

    public void setStaffPhone(String staffPhone) {
        this.staffPhone = staffPhone;
    }

    public void setReductionReason(String reason) {
        this.availabilityStatusTitle = reason;
    }
}