package com.example;

import java.util.Scanner;

public class ResultApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== STUDENT RESULT SYSTEM =====");
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Marks: ");
        int marks = sc.nextInt();

        String result;
        String grade;

        if (marks >= 90) {
            grade = "A";
            result = "PASS";
        } else if (marks >= 75) {
            grade = "B";
            result = "PASS";
        } else if (marks >= 50) {
            grade = "C";
            result = "PASS";
        } else {
            grade = "F";
            result = "FAIL";
        }

        System.out.println("\n===== RESULT =====");
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + grade);
        System.out.println("Result: " + result);
    }
}
