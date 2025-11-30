/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MarkCalculations;
public class Undergraduate extends Student {
    public Undergraduate(String kkuId, String name, int numCourses) {
        super(kkuId, name, numCourses);
    }

    @Override
    public double getPassingMark() {
        return 60;
    }
}