/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MarkCalculations;

public class Graduate extends Student {
    public Graduate(String kkuId, String name, int numCourses) {
        super(kkuId, name, numCourses);
    }

    @Override
    public double getPassingMark() {
        return 80;
    }
}