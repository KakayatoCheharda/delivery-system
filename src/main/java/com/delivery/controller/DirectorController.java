package com.delivery.controller;

import com.delivery.entity.*;
import com.delivery.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/director")
public class DirectorController {

    @Autowired
    private StaffRepository staffRepository;

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private SlotRepository slotRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private AddressClientRepository addressClientRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Autowired
    private DirectorRepository directorRepository;

    @GetMapping("/staff")
    public List<Staff> getAllStaff() {
        return staffRepository.findAll();
    }

    @GetMapping("/staff/role/{role}")
    public List<Staff> getStaffByRole(@PathVariable String role) {
        return staffRepository.findByRoleTitle(role);
    }

    @GetMapping("/staff/ogc/{ogcPhone}")
    public List<Staff> getStaffByOgc(@PathVariable String ogcPhone) {
        return staffRepository.findByOgcPhone(ogcPhone);
    }

    @PutMapping("/staff/{phone}/deactivate")
    public Staff deactivateStaff(@PathVariable String phone) {
        Staff staff = staffRepository.findById(phone).orElse(null);
        if (staff != null) {
            staff.setIsActive(false);
            staffRepository.save(staff);
        }
        return staff;
    }

    @PutMapping("/staff/{phone}/activate")
    public Staff activateStaff(@PathVariable String phone) {
        Staff staff = staffRepository.findById(phone).orElse(null);
        if (staff != null) {
            staff.setIsActive(true);
            staffRepository.save(staff);
        }
        return staff;
    }

    @GetMapping("/slots")
    public List<Slot> getAllSlots() {
        return slotRepository.findAll();
    }

    @GetMapping("/slots/pending")
    public List<Slot> getPendingSlots() {
        return slotRepository.findByAvailabilityStatusTitle("на утверждении");
    }

    @PutMapping("/slot/{staffPhone}/{slotDate}/approve")
    public Slot approveSlot(@PathVariable String staffPhone, @PathVariable String slotDate) {
        SlotId id = new SlotId();
        id.setStaffPhone(staffPhone);
        id.setSlotDate(LocalDate.parse(slotDate));

        Slot slot = slotRepository.findById(id).orElse(null);
        if (slot != null) {
            slot.setAvailabilityStatusTitle("утверждена");
            slot.setStartTimePlan(slot.getAvailabilityStartTime());
            slot.setEndTimePlan(slot.getAvailabilityEndTime());
            slot.setShiftStatusTitle("отработана полностью");
            slotRepository.save(slot);
        }
        return slot;
    }

    @PutMapping("/slot/{staffPhone}/{slotDate}/partial")
    public Slot partialApproveSlot(@PathVariable String staffPhone,
                                   @PathVariable String slotDate,
                                   @RequestParam String newStartTime,
                                   @RequestParam String newEndTime,
                                   @RequestParam String reason) {
        SlotId id = new SlotId();
        id.setStaffPhone(staffPhone);
        id.setSlotDate(LocalDate.parse(slotDate));

        Slot slot = slotRepository.findById(id).orElse(null);
        if (slot != null) {
            slot.setAvailabilityStatusTitle("частично утверждена");
            slot.setStartTimePlan(LocalDateTime.parse(newStartTime));
            slot.setEndTimePlan(LocalDateTime.parse(newEndTime));
            slot.setReductionReason(reason);
            slotRepository.save(slot);
        }
        return slot;
    }

    @PutMapping("/slot/{staffPhone}/{slotDate}/reject")
    public Slot rejectSlot(@PathVariable String staffPhone,
                           @PathVariable String slotDate,
                           @RequestParam String reason) {
        SlotId id = new SlotId();
        id.setStaffPhone(staffPhone);
        id.setSlotDate(LocalDate.parse(slotDate));

        Slot slot = slotRepository.findById(id).orElse(null);
        if (slot != null) {
            slot.setAvailabilityStatusTitle("отклонена");
            slot.setReductionReason(reason);
            slotRepository.save(slot);
        }
        return slot;
    }

    @GetMapping("/clients")
    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }

    @GetMapping("/clients/fraud")
    public List<Client> getFraudClients() {
        return clientRepository.findByIsFraudTrue();
    }

    @PutMapping("/client/{phone}/fraud")
    public Client setFraudStatus(@PathVariable String phone, @RequestParam boolean isFraud) {
        Client client = clientRepository.findById(phone).orElse(null);
        if (client != null) {
            client.setFraud(isFraud);
            clientRepository.save(client);
        }
        return client;
    }

    @PutMapping("/client/{phone}/bonus")
    public Client setBonus(@PathVariable String phone, @RequestParam int bonusAmount) {
        Client client = clientRepository.findById(phone).orElse(null);
        if (client != null) {
            client.setBonusAmount(bonusAmount);
            clientRepository.save(client);
        }
        return client;
    }

    @GetMapping("/client/{phone}/addresses")
    public List<AddressClient> getClientAddresses(@PathVariable String phone) {
        return addressClientRepository.findByClientPhone(phone);
    }

    @GetMapping("/orders")
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @GetMapping("/orders/status/{status}")
    public List<Order> getOrdersByStatus(@PathVariable String status) {
        return orderRepository.findByStatus(status);
    }

    @GetMapping("/stats/orders-by-status")
    public Map<String, Long> getOrdersByStatusStats() {
        Map<String, Long> stats = new HashMap<>();
        List<Order> orders = orderRepository.findAll();

        stats.put("новый", orders.stream().filter(o -> "новый".equals(o.getStatusTitle())).count());
        stats.put("сборка", orders.stream().filter(o -> "сборка".equals(o.getStatusTitle())).count());
        stats.put("доставка", orders.stream().filter(o -> "доставка".equals(o.getStatusTitle())).count());
        stats.put("доставлен", orders.stream().filter(o -> "доставлен".equals(o.getStatusTitle())).count());
        stats.put("отменён", orders.stream().filter(o -> "отменён".equals(o.getStatusTitle())).count());

        return stats;
    }

    @GetMapping("/stats/top-products")
    public List<Object[]> getTopProducts() {
        return orderItemRepository.findTopProducts();
    }

    @GetMapping("/stats/earnings-by-period")
    public Map<String, Object> getEarningsByPeriod(@RequestParam String fromDate,
                                                   @RequestParam String toDate) {
        LocalDateTime from = LocalDateTime.parse(fromDate + "T00:00:00");
        LocalDateTime to = LocalDateTime.parse(toDate + "T23:59:59");

        List<Order> orders = orderRepository.findAll();
        double totalRevenue = orders.stream()
                .filter(o -> "доставлен".equals(o.getStatusTitle()))
                .filter(o -> o.getRegistrationTime().isAfter(from) && o.getRegistrationTime().isBefore(to))
                .count() * 1000; // упрощённо

        Map<String, Object> result = new HashMap<>();
        result.put("totalRevenue", totalRevenue);
        result.put("ordersCount", orders.size());
        result.put("period", fromDate + " - " + toDate);

        return result;
    }

    @GetMapping("/profile/{phone}")
    public Director getDirectorProfile(@PathVariable String phone) {
        return directorRepository.findById(phone).orElse(null);
    }

    @PutMapping("/profile/{phone}")
    public Director updateProfile(@PathVariable String phone, @RequestBody Director updatedDirector) {
        Director director = directorRepository.findById(phone).orElse(null);
        if (director != null) {
            director.setLastName(updatedDirector.getLastName());
            director.setFirstName(updatedDirector.getFirstName());
            director.setPatronymic(updatedDirector.getPatronymic());
            director.setEmail(updatedDirector.getEmail());
            director.setSalary(updatedDirector.getSalary());
            directorRepository.save(director);
        }
        return director;
    }
}