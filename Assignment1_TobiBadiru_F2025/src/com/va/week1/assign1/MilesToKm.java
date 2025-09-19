package com.va.week1.assign1;

import java.util.Scanner;

public class MilesToKm {
    public void convert() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter miles: ");
        double miles = sc.nextDouble();
        double km = miles * 1.60934;
        System.out.println(miles + " miles = " + km + " kilometers.");
    }
}
