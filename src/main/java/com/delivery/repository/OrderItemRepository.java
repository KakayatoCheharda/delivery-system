package com.delivery.repository;

import com.delivery.entity.OrderItem;
import com.delivery.entity.OrderItemId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem, OrderItemId> {

    List<OrderItem> findByOrderCode(Integer orderCode);

    @Query("SELECT oi.productArticle, SUM(oi.quantity) as totalQuantity " +
            "FROM OrderItem oi " +
            "GROUP BY oi.productArticle " +
            "ORDER BY totalQuantity DESC")
    List<Object[]> findTopProducts();
}