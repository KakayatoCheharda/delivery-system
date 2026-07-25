package com.delivery.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/")
    public String index() {
        return "login";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/client/dashboard")
    public String clientDashboard() {
        return "client/dashboard";
    }

    @GetMapping("/staff/dashboard")
    public String staffDashboard() {
        return "staff/dashboard";
    }

    @GetMapping("/director/dashboard")
    public String directorDashboard() {
        return "director/dashboard";
    }
    @GetMapping("/client/catalog")
    public String clientCatalog() {
        return "client/catalog";
    }

    @GetMapping("/client/cart")
    public String clientCart() {
        return "client/cart";
    }

    @GetMapping("/client/orders")
    public String clientOrders() {
        return "client/orders";
    }

    @GetMapping("/client/profile")
    public String clientProfile() {
        return "client/profile";
    }

    @GetMapping("/client/order/{code}")
    public String clientOrderDetail() {
        return "client/order-detail";
    }

    @GetMapping("/staff/availability")
    public String staffAvailability() {
        return "staff/availability";
    }

    @GetMapping("/staff/shifts")
    public String staffShifts() {
        return "staff/shifts";
    }

    @GetMapping("/staff/earnings")
    public String staffEarnings() {
        return "staff/earnings";
    }

    @GetMapping("/courier/orders")
    public String courierOrders() {
        return "staff/courier-orders";
    }

    @GetMapping("/picker/orders")
    public String pickerOrders() {
        return "staff/picker-orders";
    }

    @GetMapping("/director/staff")
    public String directorStaff() {
        return "director/staff-management";
    }

    @GetMapping("/director/slots")
    public String directorSlots() {
        return "director/slots-approval";
    }

    @GetMapping("/director/clients")
    public String directorClients() {
        return "director/clients";
    }

    @GetMapping("/director/reports")
    public String directorReports() {
        return "director/reports";
    }

    @GetMapping("/staff/profile")
    public String staffProfile() {
        return "staff/profile";
    }

    @GetMapping("/director/profile")
    public String directorProfile() {
        return "director/profile";
    }
}