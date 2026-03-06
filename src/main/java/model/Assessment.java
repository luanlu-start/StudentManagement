/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Legion
 */
public class Assessment {
    private int id;
    private String type;
    private double weight;
    private Course course;

    public Assessment() {
    }

    public Assessment(int id, String type, double weight, Course course) {
        this.id = id;
        this.type = type;
        this.weight = weight;
        this.course = course;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    @Override
    public String toString() {
        return "Assessment{" + "id=" + id + ", type=" + type + ", weight=" + weight + ", course=" + course + '}';
    }
}
