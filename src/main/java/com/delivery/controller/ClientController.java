package com.delivery.controller;

import com.delivery.entity.AddressClient;
import com.delivery.entity.Client;
import com.delivery.entity.Order;
import com.delivery.entity.Product;
import com.delivery.repository.AddressClientRepository;
import com.delivery.repository.ClientRepository;
import com.delivery.repository.OrderRepository;
import com.delivery.repository.ProductRepository;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/client")
public class ClientController {

    private final ClientRepository clientRepository;
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final AddressClientRepository addressClientRepository;

    public ClientController(ClientRepository clientRepository, OrderRepository orderRepository, ProductRepository productRepository, AddressClientRepository addressClientRepository) {
        this.clientRepository = clientRepository;
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
        this.addressClientRepository = addressClientRepository;
    }

    @GetMapping("/{phone}")
    public Client getClient(@PathVariable String phone) {
        return clientRepository.findById(phone).orElse(null);
    }

    @GetMapping("/{phone}/orders")
    public List<Order> getClientOrders(@PathVariable String phone) {
        return orderRepository.findByClientPhone(phone);
    }

    @GetMapping("/products")
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @GetMapping("/products/category/{category}")
    public List<Product> getProductsByCategory(@PathVariable String category) {
        return productRepository.findByCategoryTitle(category);
    }

    @PostMapping("/{phone}/order")
    public Order createOrder(@PathVariable String phone,
                             @RequestParam Integer addressClientCode,
                             @RequestParam(required = false) String comment,
                             @RequestParam(defaultValue = "false") boolean leaveByDoor) {
        Order order = new Order();
        order.setClientPhone(phone);
        order.setAddressClientCode(addressClientCode);
        order.setRegistrationTime(LocalDateTime.now());
        order.setComment(comment);
        order.setLeaveByDoor(leaveByDoor);
        order.setStatusTitle("новый");
        order.setComplaintStatusTitle("без жалобы");

        return orderRepository.save(order);
    }

    @GetMapping("/me")
    public String getCurrentUser(org.springframework.security.core.Authentication auth) {
        return "Current user: " + auth.getName();
    }

    @GetMapping("/{phone}/addresses")
    public List<AddressClient> getClientAddresses(@PathVariable String phone) {
        return addressClientRepository.findByClientPhone(phone);
    }

    @PutMapping("/{phone}/profile")
    public Client updateProfile(@PathVariable String phone, @RequestBody Client updatedClient) {
        Client client = clientRepository.findById(phone).orElse(null);
        if (client != null) {
            client.setLastName(updatedClient.getLastName());
            client.setFirstName(updatedClient.getFirstName());
            client.setPatronymic(updatedClient.getPatronymic());
            client.setEmail(updatedClient.getEmail());
            clientRepository.save(client);
        }
        return client;
    }

    @PostMapping("/{phone}/address")
    public AddressClient addAddress(@PathVariable String phone, @RequestBody AddressClient address) {
        address.setClientPhone(phone);
        return addressClientRepository.save(address);
    }

    @DeleteMapping("/address/{code}")
    public void deleteAddress(@PathVariable Integer code) {
        addressClientRepository.deleteById(code);
    }
}