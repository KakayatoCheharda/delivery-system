package com.delivery.entity;

import javax.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "product")
public class Product {
    @Id
    @Column(name = "article", length = 20)
    private String article;

    @Column(name = "title", nullable = false, unique = true)
    private String title;

    @Column(name = "category_title")
    private String categoryTitle;

    @Column(name = "price", nullable = false)
    private BigDecimal price;

    @Column(name = "weight_kg", nullable = false)
    private BigDecimal weightKg;

    public BigDecimal getWeightKg() {
        return weightKg;
    }

    public void setWeightKg(BigDecimal weightKg) {
        this.weightKg = weightKg;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Product() {

    }

    public Product(String article, String title, String categoryTitle, BigDecimal price, BigDecimal weightKg) {
        this.article = article;
        this.title = title;
        this.categoryTitle = categoryTitle;
        this.price = price;
        this.weightKg = weightKg;
    }

    public String getCategoryTitle() {
        return categoryTitle;
    }

    public void setCategoryTitle(String categoryTitle) {
        this.categoryTitle = categoryTitle;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getArticle() {
        return article;
    }

    public void setArticle(String article) {
        this.article = article;
    }
}