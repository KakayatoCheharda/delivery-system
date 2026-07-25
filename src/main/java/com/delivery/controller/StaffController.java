package com.delivery.controller;

import com.delivery.entity.*;
import com.delivery.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/staff")
public class StaffController {

    @Autowired
    private StaffRepository staffRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private SlotRepository slotRepository;

    @Autowired
    private PickingRepository pickingRepository;

    @Autowired
    private DeliveryRepository deliveryRepository;

    @GetMapping("/{phone}")
    public Staff getStaff(@PathVariable String phone) {
        return staffRepository.findById(phone).orElse(null);
    }

    @GetMapping("/{phone}/role")
    public String getStaffRole(@PathVariable String phone) {
        Staff staff = staffRepository.findById(phone).orElse(null);
        return staff != null ? staff.getRoleTitle() : null;
    }

    @GetMapping("/{phone}/picker-orders")
    public List<Order> getPickerOrders(@PathVariable String phone) {
        return orderRepository.findByPickingStaffPhone(phone);
    }

    @GetMapping("/{phone}/courier-orders")
    public List<Order> getCourierOrders(@PathVariable String phone) {
        return orderRepository.findByDeliveryStaffPhone(phone);
    }

    @PostMapping("/picker/{orderCode}/start")
    public Order startPicking(@PathVariable Integer orderCode, @RequestParam String staffPhone) {
        Order order = orderRepository.findById(orderCode).orElse(null);
        if (order != null && order.getPickingCode() == null) {
            Picking picking = new Picking();
            picking.setStaffPhone(staffPhone);
            picking.setStartTime(LocalDateTime.now());
            picking = pickingRepository.save(picking);

            order.setPickingCode(picking.getCode());
            order.setPickingStartTime(LocalDateTime.now());
            order.setStatusTitle("сборка");
            orderRepository.save(order);
        }
        return order;
    }

    @PostMapping("/picker/{orderCode}/finish")
    public Order finishPicking(@PathVariable Integer orderCode) {
        Order order = orderRepository.findById(orderCode).orElse(null);
        if (order != null && order.getPickingCode() != null) {
            Picking picking = pickingRepository.findById(order.getPickingCode()).orElse(null);
            if (picking != null) {
                picking.setEndTime(LocalDateTime.now());
                pickingRepository.save(picking);
            }
            order.setPickingEndTime(LocalDateTime.now());
            order.setStatusTitle("доставка");
            orderRepository.save(order);
        }
        return order;
    }

    @PostMapping("/courier/{orderCode}/start")
    public Order startDelivery(@PathVariable Integer orderCode, @RequestParam String staffPhone) {
        Order order = orderRepository.findById(orderCode).orElse(null);
        if (order != null && order.getDeliveryCode() == null) {
            Delivery delivery = new Delivery();
            delivery.setStaffPhone(staffPhone);
            delivery.setStartTime(LocalDateTime.now());
            delivery = deliveryRepository.save(delivery);

            order.setDeliveryCode(delivery.getCode());
            order.setDeliveryStartTime(LocalDateTime.now());
            order.setStatusTitle("доставка");
            orderRepository.save(order);
        }
        return order;
    }

    @PostMapping("/courier/{orderCode}/finish")
    public Order finishDelivery(@PathVariable Integer orderCode) {
        Order order = orderRepository.findById(orderCode).orElse(null);
        if (order != null && order.getDeliveryCode() != null) {
            Delivery delivery = deliveryRepository.findById(order.getDeliveryCode()).orElse(null);
            if (delivery != null) {
                delivery.setEndTime(LocalDateTime.now());
                deliveryRepository.save(delivery);
            }
            order.setDeliveryEndTime(LocalDateTime.now());
            order.setStatusTitle("доставлен");
            orderRepository.save(order);
        }
        return order;
    }

    @GetMapping("/{phone}/slots")
    public List<Slot> getStaffSlots(@PathVariable String phone) {
        return slotRepository.findByStaffPhone(phone);
    }

    @PostMapping("/{phone}/slot")
    public Slot createSlot(@PathVariable String phone,
                           @RequestParam String date,
                           @RequestParam String startTime,
                           @RequestParam String endTime) {
        Slot slot = new Slot();
        slot.setStaffPhone(phone);
        slot.setSlotDate(LocalDate.parse(date));
        slot.setAvailabilityStartTime(LocalDateTime.parse(startTime));
        slot.setAvailabilityEndTime(LocalDateTime.parse(endTime));
        slot.setAvailabilityStatusTitle("на утверждении");
        return slotRepository.save(slot);
    }

    @GetMapping("/{phone}/earnings")
    public Object getEarnings(@PathVariable String phone,
                              @RequestParam String fromDate,
                              @RequestParam String toDate) {
        List<Slot> slots = slotRepository.findByStaffPhoneAndSlotDateBetween(
                phone, LocalDate.parse(fromDate), LocalDate.parse(toDate));

        long totalHours = 0;
        for (Slot slot : slots) {
            if (slot.getStartTimeFact() != null && slot.getEndTimeFact() != null) {
                totalHours += java.time.Duration.between(slot.getStartTimeFact(), slot.getEndTimeFact()).toHours();
            }
        }

        return java.util.Map.of(
                "totalHours", totalHours,
                "hourlyRate", 150.0,
                "totalAmount", totalHours * 150.0
        );
    }

    @PutMapping("/{phone}/profile")
    public Staff updateProfile(@PathVariable String phone, @RequestBody Staff updatedStaff) {
        Staff staff = staffRepository.findById(phone).orElse(null);
        if (staff != null) {
            staff.setLastName(updatedStaff.getLastName());
            staff.setFirstName(updatedStaff.getFirstName());
            staff.setPatronymic(updatedStaff.getPatronymic());
            staff.setEmail(updatedStaff.getEmail());
            staffRepository.save(staff);
        }
        return staff;
    }
}