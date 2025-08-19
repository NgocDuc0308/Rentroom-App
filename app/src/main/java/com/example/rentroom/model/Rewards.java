package com.example.rentroom.model;

import java.io.Serializable;

public class Rewards implements Serializable {
    private String discount;
    private String description;
    private String title;
    private Integer status;
    String idReward;

    public String getIdReward() {
        return idReward;
    }

    public void setIdReward(String idReward) {
        this.idReward = idReward;
    }

    public Rewards() {
    }

    public Rewards(String discount, String description, String title) {
        this.discount = discount;
        this.description = description;
        this.title = title;
    }

    public String getDiscount() {
        return discount;
    }

    public String getDescription() {
        return description;
    }

    public String getTitle() {
        return title;
    }

    public void setDiscount(String discount) {
        this.discount = discount;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }
}
