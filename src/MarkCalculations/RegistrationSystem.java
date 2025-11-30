/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MarkCalculations;

import java.io.*;
import java.util.*;

public class RegistrationSystem {
    ArrayList<Student> students = new ArrayList<>();
    private final String FILENAME = "students.txt";

    public RegistrationSystem() {
        loadFromFile();
    }

    public void loadFromFile() {
        try {
            File file = new File(FILENAME);
            if (!file.exists()) return;

            Scanner sc = new Scanner(file);
            while (sc.hasNextLine()) {
                String line = sc.nextLine().trim();
                if (line.isEmpty()) continue;
                String[] data = line.split(",");
                String type = data[0];
                String id = data[1];
                String name = data[2];
                int num = Integer.parseInt(data[3]);

                Student s = type.equalsIgnoreCase("U")
                        ? new Undergraduate(id, name, num)
                        : new Graduate(id, name, num);

                for (int i = 0; i < num; i++) {
                    s.marks[i] = Double.parseDouble(data[4 + i]);
                }

                students.add(s);
            }
            sc.close();
        } catch (Exception e) {
            System.out.println("Error loading file: " + e.getMessage());
        }
    }

    public void saveToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILENAME))) {
            for (Student s : students) {
                pw.print((s instanceof Undergraduate ? "U" : "G") + "," +
                        s.kkuId + "," + s.name + "," + s.numCourses);
                for (double m : s.marks) pw.print("," + m);
                pw.println();
            }
        } catch (Exception e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    public void addStudent() {
        Scanner sc = new Scanner(System.in);

        String id;
        do {
            System.out.print("Enter KKU ID (9 digits, starts with 4): ");
            id = sc.nextLine().trim();
        } while (!id.matches("4\\d{8}"));

        System.out.print("Enter Name: ");
        String name = sc.nextLine().trim();

        int num;
        do {
            System.out.print("Number of Courses (1–10): ");
            while (!sc.hasNextInt()) {
                sc.next(); System.out.print("Please enter a number: ");
            }
            num = sc.nextInt();
        } while (num < 1 || num > 10);

        System.out.print("Graduate (G) or Undergraduate (U)?: ");
        char t = sc.next().toUpperCase().charAt(0);
        sc.nextLine(); // consume newline

        Student s = (t == 'U') ? new Undergraduate(id, name, num) : new Graduate(id, name, num);

        students.add(s);
        saveToFile();
        System.out.println("Student added successfully!");
    }

    public void enterMarks() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Student ID: ");
        String id = sc.nextLine().trim();

        for (Student s : students) {
            if (s.kkuId.equals(id)) {
                for (int i = 0; i < s.numCourses; i++) {
                    double m;
                    do {
                        System.out.print("Enter mark for course " + (i + 1) + " (0-100): ");
                        while (!sc.hasNextDouble()) {
                            sc.next(); System.out.print("Enter a valid number: ");
                        }
                        m = sc.nextDouble();
                    } while (m < 0 || m > 100);
                    s.marks[i] = m;
                }
                saveToFile();
                System.out.println("Marks saved.");
                return;
            }
        }
        System.out.println("Student not found.");
    }

    public void displayStudentDetails() {
        if (students.isEmpty()) {
            System.out.println("No students registered.");
            return;
        }
        for (Student s : students) {
            s.displayStudentDetails();
            System.out.println("Average: " + String.format("%.2f", s.calculateAverage()));
            System.out.println("Max: " + s.findMax());
            System.out.println("Min: " + s.findMin());
            System.out.println(s.isPass() ? "PASS" : "FAIL");
            System.out.println("---------------------------");
        }
    }

    public void displayMarksInfo() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Student ID: ");
        String id = sc.nextLine().trim();

        for (Student s : students) {
            if (s.kkuId.equals(id)) {
                s.displayStudentDetails();
                System.out.println("Average = " + String.format("%.2f", s.calculateAverage()));
                System.out.println("Maximum = " + s.findMax());
                System.out.println("Minimum = " + s.findMin());
                System.out.println(s.isPass() ? "PASS" : "FAIL ");
                return;
            }
        }
        System.out.println("Student not found.");
    }

    public void modifyMarks() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Student ID: ");
        String id = sc.nextLine().trim();

        for (Student s : students) {
            if (s.kkuId.equals(id)) {
                for (int i = 0; i < s.numCourses; i++) {
                    double m;
                    do {
                        System.out.print("New mark for course " + (i + 1) + " (0-100): ");
                        while (!sc.hasNextDouble()) {
                            sc.next(); System.out.print("Enter a valid number: ");
                        }
                        m = sc.nextDouble();
                    } while (m < 0 || m > 100);
                    s.marks[i] = m;
                }
                saveToFile();
                System.out.println("Marks updated.");
                return;
            }
        }
        System.out.println("Student not found.");
    }
}