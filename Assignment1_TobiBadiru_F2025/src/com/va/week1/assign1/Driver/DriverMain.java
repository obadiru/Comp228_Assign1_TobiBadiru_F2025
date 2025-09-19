package com.va.week1.assign1.Driver;

import java.util.Scanner;

import com.va.week1.assign1.CadToUsd;
import com.va.week1.assign1.GradeCalculation;
import com.va.week1.assign1.LitersToGallons;
import com.va.week1.assign1.MilesToKm;

public class DriverMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\nChoose an option:");
            System.out.println("1. Grade Calculation");
            System.out.println("2. Miles to Kilometers");
            System.out.println("3. Liters to Gallons");
            System.out.println("4. CAD to USD");
            System.out.println("0. Exit");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    new GradeCalculation().GradeCalc();
                    break;
                case 2:
                    new MilesToKm().convert();
                    break;
                case 3:
                    new LitersToGallons().convert();
                    break;
                case 4:
                    new CadToUsd().convert();
                    break;
                case 0:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice, try again.");
            }
        } while (choice != 0);

        sc.close();
    }
}
