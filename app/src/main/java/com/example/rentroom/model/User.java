package com.example.rentroom.model;

public class User {
    String mobile;
    String name;
    String passWord;
    String role;
    Reward reward;
    String email;
    String id;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public User() {
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Reward getReward() {
        return reward;
    }

    public void setReward(Reward reward) {
        this.reward = reward;
    }

    public String getRole() {
        return role;
    }

    public User(String mobile, String name, String passWord, String role, Reward reward, String email, String id) {
        this.mobile = mobile;
        this.name = name;
        this.passWord = passWord;
        this.role = role;
        this.reward = reward;
        this.email = email;
        this.id = id;
    }

    //    public User(String mobile, String name, String passWord) {
//        this.mobile = mobile;
//        this.name = name;
//        this.passWord = passWord;
//    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassWord() {
        return passWord;
    }

    public void setPassWord(String passWord) {
        this.passWord = passWord;
    }
}
