package com.va.week1.assign1;

import java.util.Scanner;

public class CadToUsd {
    public void convert() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter amount in CAD: ");
        double cad = sc.nextDouble();

        double rate = 0.73;
        double usd = cad * rate;

        System.out.println(cad + " CAD = " + usd + " USD (Rate: " + rate + ")");
    }
}
