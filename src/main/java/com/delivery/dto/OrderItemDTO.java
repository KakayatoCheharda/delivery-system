package com.delivery.dto;

public class OrderItemDTO {
    private String article;
    private Integer quantity;

    public String getArticle() { return article; }

    public void setArticle(String article) { this.article = article; }

    public Integer getQuantity() { return quantity; }

    public void setQuantity(Integer quantity) { this.quantity = quantity; }
}