package com.delivery.repository;

import com.delivery.entity.Slot;
import com.delivery.entity.SlotId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface SlotRepository extends JpaRepository<Slot, SlotId> {
    List<Slot> findByStaffPhone(String staffPhone);
    List<Slot> findByAvailabilityStatusTitle(String status);
    List<Slot> findBySlotDateBetween(LocalDate startDate, LocalDate endDate);
    List<Slot> findByStaffPhoneAndSlotDateBetween(String staffPhone, LocalDate fromDate, LocalDate toDate);
}