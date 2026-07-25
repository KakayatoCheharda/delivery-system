package com.delivery.entity;

import javax.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "order_item")
@IdClass(OrderItemId.class)
public class OrderItem {

    @Id
    @Column(name = "order_code")
    private Integer orderCode;

    @Id
    @Column(name = "product_article")
    private String productArticle;

    @Column(name = "quantity")
    private Integer quantity;

    @Column(name = "reject_reason_title")
    private String rejectReasonTitle;

    public Integer getOrderCode() {
        return orderCode;
    }

    public void setOrderCode(Integer orderCode) {
        this.orderCode = orderCode;
    }

    public String getProductArticle() {
        return productArticle;
    }

    public void setProductArticle(String productArticle) {
        this.productArticle = productArticle;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public String getRejectReasonTitle() {
        return rejectReasonTitle;
    }

    public void setRejectReasonTitle(String rejectReasonTitle) {
        this.rejectReasonTitle = rejectReasonTitle;
    }
}