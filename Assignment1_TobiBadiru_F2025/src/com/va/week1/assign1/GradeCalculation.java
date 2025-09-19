package com.va.week1.assign1;

import java.util.Scanner;

public class GradeCalculation {
    public void GradeCalc() {
        Scanner sc = new Scanner(System.in);
        int[] marks = new int[6];
        float total = 0, avg;

        for (int i = 0; i < 6; i++) {
            System.out.print("Enter marks for subject " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
            total += marks[i];
        }

        avg = total / 6;
        char grade;
        if (avg >= 90) grade = 'A';
        else if (avg >= 80) grade = 'B';
        else if (avg >= 70) grade = 'C';
        else if (avg >= 60) grade = 'D';
        else grade = 'F';

        System.out.println("Average: " + avg + " | Grade: " + grade);
    }
}
