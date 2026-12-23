package com.tka_inheritance6;

import java.util.Scanner;

public class LandlinePhone extends Phone {
    private String connectionType;
    private double cordLengthMeters;
    private boolean hasCallerId;

    public LandlinePhone() {
        super();
        setTypeOfPhone("LandlinePhone");
    }

    public LandlinePhone(String brand, double price, String connectionType, double cordLengthMeters, boolean hasCallerId) {
        super("LandlinePhone", brand, price);
        this.connectionType = connectionType;
        this.cordLengthMeters = cordLengthMeters;
        this.hasCallerId = hasCallerId;
    }

    public String getConnectionType() {
        return connectionType;
    }

    public void setConnectionType(String connectionType) {
        this.connectionType = connectionType;
    }

    public double getCordLengthMeters() {
        return cordLengthMeters;
    }

    public void setCordLengthMeters(double cordLengthMeters) {
        this.cordLengthMeters = cordLengthMeters;
    }

    public boolean isHasCallerId() {
        return hasCallerId;
    }

    public void setHasCallerId(boolean hasCallerId) {
        this.hasCallerId = hasCallerId;
    }

    @Override
    public void acceptDetails(Scanner scan) {
        setTypeOfPhone("LandlinePhone");
        super.acceptDetails(scan);

        System.out.print("Enter connection type (Wired/Cordless): ");
        setConnectionType(scan.nextLine());

        System.out.print("Enter cord length (meters): ");
        setCordLengthMeters(Double.parseDouble(scan.nextLine()));

        System.out.print("Has Caller ID (true/false): ");
        setHasCallerId(Boolean.parseBoolean(scan.nextLine()));
    }

    @Override
    public void showDetails() {
        super.showDetails();
        System.out.println("LandlinePhone -> Connection: " + connectionType + ", Cord: " + cordLengthMeters + " m, Caller ID: " + hasCallerId);
    }
}