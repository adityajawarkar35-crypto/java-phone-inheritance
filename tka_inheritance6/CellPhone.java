package com.tka_inheritance6;

import java.util.Scanner;

public class CellPhone extends Phone {
    private String keypadType;
    private int batteryMah;
    private boolean hasFmRadio;

    public CellPhone() {
        super();
        setTypeOfPhone("CellPhone");
    }

    public CellPhone(String brand, double price, String keypadType, int batteryMah, boolean hasFmRadio) {
        super("CellPhone", brand, price);
        this.keypadType = keypadType;
        this.batteryMah = batteryMah;
        this.hasFmRadio = hasFmRadio;
    }

    public String getKeypadType() {
        return keypadType;
    }

    public void setKeypadType(String keypadType) {
        this.keypadType = keypadType;
    }

    public int getBatteryMah() {
        return batteryMah;
    }

    public void setBatteryMah(int batteryMah) {
        this.batteryMah = batteryMah;
    }

    public boolean isHasFmRadio() {
        return hasFmRadio;
    }

    public void setHasFmRadio(boolean hasFmRadio) {
        this.hasFmRadio = hasFmRadio;
    }

    @Override
    public void acceptDetails(Scanner scan) {
        setTypeOfPhone("CellPhone");
        super.acceptDetails(scan);

        System.out.print("Enter keypad type (T9/Numeric): ");
        setKeypadType(scan.nextLine());

        System.out.print("Enter battery (mAh): ");
        setBatteryMah(Integer.parseInt(scan.nextLine()));

        System.out.print("Has FM radio (true/false): ");
        setHasFmRadio(Boolean.parseBoolean(scan.nextLine()));
        
        if(hasFmRadio==true) {
        	System.out.println("yes");
        }
        else if(hasFmRadio==false) {
        	System.out.println("no");
        }
    }

    @Override
    public void showDetails() {
        super.showDetails();
        System.out.println("CellPhone -> Keypad: " + keypadType + ", Battery: " + batteryMah + " mAh, FM: " + hasFmRadio);
    }
}
