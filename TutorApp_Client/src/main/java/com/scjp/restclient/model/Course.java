package com.scjp.restclient.model;

import java.math.BigDecimal;

public class Course {

    private Long id;
    private String name;
    private String taughtBy;
    private BigDecimal price;
    private Double rating;

    public Course() {
    }

    public Course(Long id, String name, String taughtBy, BigDecimal price, Double rating) {
        this.id = id;
        this.name = name;
        this.taughtBy = taughtBy;
        this.price = price;
        this.rating = rating;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTaughtBy() {
        return taughtBy;
    }

    public void setTaughtBy(String taughtBy) {
        this.taughtBy = taughtBy;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }
}
