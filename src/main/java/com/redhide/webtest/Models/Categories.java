package com.redhide.webtest.Models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Categories {
    @Id
    @GeneratedValue()
    public Long id;

    public String name;
}
