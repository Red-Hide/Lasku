package com.redhide.webtest.Models;

import jakarta.persistence.*;

@Entity
public class Invoice {
    @Id
    @GeneratedValue()
    public Long id;

    public String label;
    public int amount;

    @ManyToOne
    @JoinColumn(name = "category_id")
    public Categories category;

    @ManyToOne
    @JoinColumn(name = "user_id")
    public User user;
}
