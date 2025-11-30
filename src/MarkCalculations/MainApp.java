/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package MarkCalculations;

import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        System.setProperty("file.encoding", "UTF-8");
        RegistrationSystem system = new RegistrationSystem();
        Scanner sc = new Scanner(System.in);

        int choice;
        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Enter Student Details");
            System.out.println("2. Enter Marks");
            System.out.println("3. Display Marks Info");
            System.out.println("4. Display Student Details");
            System.out.println("5. Modify Marks");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            while (!sc.hasNextInt()) {
                sc.next(); System.out.print("Enter a valid choice: ");
            }
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> system.addStudent();
                case 2 -> system.enterMarks();
                case 3 -> system.displayMarksInfo();
                case 4 -> system.displayStudentDetails();
                case 5 -> system.modifyMarks();
                case 6 -> {
                    system.saveToFile();
                    System.out.println("Data saved. Exiting...");
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 6);
    }
}