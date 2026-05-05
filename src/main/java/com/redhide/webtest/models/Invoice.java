package com.redhide.webtest.models;

import jakarta.persistence.*;

@Entity
public class Invoice {
    @Id
    @GeneratedValue()
    public Long id;

    public String label;
    public Double amount;

    @ManyToOne
    @JoinColumn(name = "category_id")
    public Category category;

    @ManyToOne
    @JoinColumn(name = "user_id")
    public User user;

    public Invoice() {}

    public Invoice(String label, Double amount, Category category, User user) {
        this.label = label;
        this.amount = amount;
        this.category = category;
        this.user = user;
    }
}
