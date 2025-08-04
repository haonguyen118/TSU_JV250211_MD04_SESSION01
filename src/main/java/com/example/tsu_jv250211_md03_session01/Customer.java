package com.example.tsu_jv250211_md03_session01;

import java.time.LocalDate;

public class Customer {
    private int id;
    private String name;
    private LocalDate birthDate;
    private String address;
    private String image;

    public Customer(int id, String name, LocalDate birthDate, String address, String image) {
        this.id = id;
        this.name = name;
        this.birthDate = birthDate;
        this.address = address;
        this.image = image;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }
}
