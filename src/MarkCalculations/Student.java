/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MarkCalculations;
import java.util.Arrays;

public abstract class Student implements MarkCalculations {
    protected String kkuId;
    protected String name;
    protected int numCourses;
    protected double[] marks;

    public Student(String kkuId, String name, int numCourses) {
        this.kkuId = kkuId;
        this.name = name;
        this.numCourses = numCourses;
        this.marks = new double[numCourses];
    }

    public abstract double getPassingMark();

    @Override
    public double calculateAverage() {
        double sum = 0;
        for (double m : marks) sum += m;
        return numCourses > 0 ? sum / numCourses : 0;
    }

    @Override
    public double findMax() {
        if (numCourses == 0) return 0;
        double max = marks[0];
        for (double m : marks) if (m > max) max = m;
        return max;
    }

    @Override
    public double findMin() {
        if (numCourses == 0) return 0;
        double min = marks[0];
        for (double m : marks) if (m < min) min = m;
        return min;
    }

    @Override
    public boolean isPass() {
        return calculateAverage() >= getPassingMark();
    }

    public void displayStudentDetails() {
        System.out.println("KKU ID: " + kkuId);
        System.out.println("Name: " + name);
        System.out.println("Number of Courses: " + numCourses);
        System.out.println("Marks: " + Arrays.toString(marks));
    }
}