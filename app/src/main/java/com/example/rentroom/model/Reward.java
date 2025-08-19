package com.example.rentroom.model;

import java.io.Serializable;

public class Reward implements Serializable {

    Integer coupon;
    Integer point;
    Integer stamp;

    public Reward() {
    }

    public Integer getCoupon() {
        return coupon;
    }

    public void setCoupon(Integer coupon) {
        this.coupon = coupon;
    }

    public Integer getPoint() {
        return point;
    }

    public void setPoint(Integer point) {
        this.point = point;
    }

    public Integer getStamp() {
        return stamp;
    }

    public void setStamp(Integer stamp) {
        this.stamp = stamp;
    }
}
