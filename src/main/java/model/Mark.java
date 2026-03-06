/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 * Mark model class
 * @author Legion
 */
public class Mark {
    private Enrollment enrollment;
    private Assessment assessment;
    private double mark;

    public Mark() {
    }

    public Mark(Enrollment enrollment, Assessment assessment, double mark) {
        this.enrollment = enrollment;
        this.assessment = assessment;
        this.mark = mark;
    }

    public Enrollment getEnrollment() {
        return enrollment;
    }

    public void setEnrollment(Enrollment enrollment) {
        this.enrollment = enrollment;
    }

    public Assessment getAssessment() {
        return assessment;
    }

    public void setAssessment(Assessment assessment) {
        this.assessment = assessment;
    }

    public double getMark() {
        return mark;
    }

    public void setMark(double mark) {
        this.mark = mark;
    }

    @Override
    public String toString() {
        return "Mark{" + 
                "enrollment=" + enrollment + 
                ", assessment=" + assessment + 
                ", mark=" + mark + 
                '}';
    }
}
