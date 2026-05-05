package com.redhide.webtest.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class User {
    @Id
    @GeneratedValue()
    public Long id;

    public String name;

    public User() {
    }
    public User(String name) {
        this.name = name;
    }
}
