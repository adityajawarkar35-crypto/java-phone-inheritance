package com.tka_inheritance6;

import java.util.Scanner;

public class Phone {
    private String typeOfPhone;
    private String brand;
    private double price;

    public Phone() {
        super();
    }

    public Phone(String typeOfPhone, String brand, double price) {
        super();
        this.typeOfPhone = typeOfPhone;
        this.brand = brand;
        this.price = price;
    }

    public String getTypeOfPhone() {
        return typeOfPhone;
    }

    public void setTypeOfPhone(String typeOfPhone) {
        this.typeOfPhone = typeOfPhone;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void acceptDetails(Scanner scan) {
        System.out.print("Enter brand: ");
        setBrand(scan.nextLine());

        System.out.print("Enter price: ");
        setPrice(Double.parseDouble(scan.nextLine()));
    }

    public void showDetails() {
        System.out.println("Type: " + typeOfPhone + " | Brand: " + brand + " | Price: " + price);
    }
}