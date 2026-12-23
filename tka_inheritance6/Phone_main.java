package com.tka_inheritance6;

import java.util.Scanner;

public class Phone_main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        Phone cell = new CellPhone();
        System.out.println("--- Enter CellPhone Details ---");
        cell.acceptDetails(scan);
        cell.showDetails();

        System.out.println();

        Phone smart = new SmartPhone();
        System.out.println("--- Enter SmartPhone Details ---");
        smart.acceptDetails(scan);
        smart.showDetails();

        System.out.println();

        Phone landline = new LandlinePhone();
        System.out.println("--- Enter LandlinePhone Details ---");
        landline.acceptDetails(scan);
        landline.showDetails();

        scan.close();
    }
}
