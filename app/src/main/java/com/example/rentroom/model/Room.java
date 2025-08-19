package com.example.rentroom.model;

import java.io.Serializable;
import java.util.ArrayList;

public class Room implements Serializable {
    public String img;
    public String numOfRoomFlashSale;
    public String moneyMonth;
    public String money;
    public String location;
    public String nameHotel;
    public String timeDiscount;
    public String dienTich;
    public String phongNgu;
    public String description;
    ArrayList<ImageList> ImageList;
    public Integer status;
    public Integer type;
    public Integer typeRoom;
    public String idRoom;

    public String getIdRoom() {
        return idRoom;
    }

    public void setIdRoom(String idRoom) {
        this.idRoom = idRoom;
    }

    public Integer getTypeRoom() {
        return typeRoom;
    }

    public void setTypeRoom(Integer typeRoom) {
        this.typeRoom = typeRoom;
    }
// typeRoom=1 -> villa
    //typeRoom=2 -> apartment


    // type=1 -> flashSale
    // type=2-> Special
    // type=3-> suggest


    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public ArrayList<ImageList> getImgList() {
        return ImageList;
    }

    detail detail;


    public String getDienTich() {
        return dienTich;
    }

    public String getPhongNgu() {
        return phongNgu;
    }

    public String getDescription() {
        return description;
    }

    public void setDienTich(String dienTich) {
        this.dienTich = dienTich;
    }

    public void setPhongNgu(String phongNgu) {
        this.phongNgu = phongNgu;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setImgList(ArrayList<ImageList> ImageList) {
        this.ImageList = ImageList;
    }

    public void setDetail(com.example.rentroom.model.detail detail) {
        this.detail = detail;
    }

    public detail getDetail() {
        return detail;
    }


    public String getTimeDiscount() {
        return timeDiscount;
    }

    public void setTimeDiscount(String timeDiscount) {
        this.timeDiscount = timeDiscount;
    }

    public Room() {
    }

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = img;
    }

    public String getNumOfRoomFlashSale() {
        return numOfRoomFlashSale;
    }

    public void setNumOfRoomFlashSale(String numOfRoomFlashSale) {
        this.numOfRoomFlashSale = numOfRoomFlashSale;
    }

    public String getMoneyMonth() {
        return moneyMonth;
    }

    public void setMoneyMonth(String moneyMonth) {
        this.moneyMonth = moneyMonth;
    }

    public String getMoney() {
        return money;
    }

    public void setMoney(String money) {
        this.money = money;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getNameHotel() {
        return nameHotel;
    }

    public void setNameHotel(String nameHotel) {
        this.nameHotel = nameHotel;
    }
}
