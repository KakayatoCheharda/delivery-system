package com.delivery.repository;

import com.delivery.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface OrderRepository extends JpaRepository<Order, Integer> {

    List<Order> findByClientPhone(String clientPhone);

    Optional<Order> findByCode(Integer code);

    @Query("SELECT o FROM Order o WHERE o.statusTitle = :status")
    List<Order> findByStatus(@Param("status") String status);

    @Query("SELECT o FROM Order o WHERE o.clientPhone = :phone AND o.statusTitle != 'доставлен' AND o.statusTitle != 'отменён'")
    List<Order> findActiveOrdersByClient(@Param("phone") String phone);

    @Query("SELECT o FROM Order o WHERE o.pickingCode IN (SELECT p.code FROM Picking p WHERE p.staffPhone = :staffPhone)")
    List<Order> findByPickingStaffPhone(@Param("staffPhone") String staffPhone);

    @Query("SELECT o FROM Order o WHERE o.deliveryCode IN (SELECT d.code FROM Delivery d WHERE d.staffPhone = :staffPhone)")
    List<Order> findByDeliveryStaffPhone(@Param("staffPhone") String staffPhone);
}