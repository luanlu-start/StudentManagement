/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Legion
 */
public class Enrollment {
    private int id;
    private Student student;
    private Classes cls;

    public Enrollment() {
    }

    public Enrollment(int id, Student student, Classes cls) {
        this.id = id;
        this.student = student;
        this.cls = cls;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Classes getCls() {
        return cls;
    }

    public void setCls(Classes cls) {
        this.cls = cls;
    }

    @Override
    public String toString() {
        return "Enrollment{" + "id=" + id + ", student=" + student + ", cls=" + cls + '}';
    }

   
}
