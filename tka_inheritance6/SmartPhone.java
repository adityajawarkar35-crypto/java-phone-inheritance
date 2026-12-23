package com.tka_inheritance6;

import java.util.Scanner;

public class SmartPhone extends Phone {
    private String os;
    private int ramGb;
    private int storageGb;

    public SmartPhone() {
        super();
        setTypeOfPhone("SmartPhone");
    }

    public SmartPhone(String brand, double price, String os, int ramGb, int storageGb) {
        super("SmartPhone", brand, price);
        this.os = os;
        this.ramGb = ramGb;
        this.storageGb = storageGb;
    }

    public String getOs() {
        return os;
    }

    public void setOs(String os) {
        this.os = os;
    }

    public int getRamGb() {
        return ramGb;
    }

    public void setRamGb(int ramGb) {
        this.ramGb = ramGb;
    }

    public int getStorageGb() {
        return storageGb;
    }

    public void setStorageGb(int storageGb) {
        this.storageGb = storageGb;
    }

    @Override
    public void acceptDetails(Scanner scan) {
        setTypeOfPhone("SmartPhone");
        super.acceptDetails(scan);

        System.out.print("Enter OS (Android/iOS): ");
        setOs(scan.nextLine());

        System.out.print("Enter RAM (GB): ");
        setRamGb(Integer.parseInt(scan.nextLine()));

        System.out.print("Enter Storage (GB): ");
        setStorageGb(Integer.parseInt(scan.nextLine()));
    }

    @Override
    public void showDetails() {
        super.showDetails();
        System.out.println("SmartPhone -> OS: " + os + ", RAM: " + ramGb + " GB, Storage: " + storageGb + " GB");
    }
}