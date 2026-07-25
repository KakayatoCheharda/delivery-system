package com.delivery.entity;

import java.io.Serializable;
import java.time.LocalDate;

public class SlotId implements Serializable {
    private String staffPhone;
    private LocalDate slotDate;

    public String getStaffPhone() {
        return staffPhone;
    }

    public void setStaffPhone(String staffPhone) {
        this.staffPhone = staffPhone;
    }

    public LocalDate getSlotDate() {
        return slotDate;
    }

    public void setSlotDate(LocalDate slotDate) {
        this.slotDate = slotDate;
    }

    public SlotId(String staffPhone, LocalDate slotDate) {
        this.staffPhone = staffPhone;
        this.slotDate = slotDate;
    }

    public SlotId() {
    }
}