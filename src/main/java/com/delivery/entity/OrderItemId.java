package com.delivery.entity;

import java.io.Serializable;
import java.util.Objects;

public class OrderItemId implements Serializable {

    private Integer orderCode;
    private String productArticle;

    public OrderItemId() {}

    public OrderItemId(Integer orderCode, String productArticle) {
        this.orderCode = orderCode;
        this.productArticle = productArticle;
    }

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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        OrderItemId that = (OrderItemId) o;
        return Objects.equals(orderCode, that.orderCode) &&
                Objects.equals(productArticle, that.productArticle);
    }

    @Override
    public int hashCode() {
        return Objects.hash(orderCode, productArticle);
    }
}