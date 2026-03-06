/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Legion
 */
public class Classes {
    private int id;
    private String code;     
    private String room;     
    private String schedule; 

    private Course course;
    private Lecturer lecturer; 
    private Semester semester;
    
    private int studentCount;

    public Classes() {
    }

    public Classes(int id, String code, String room, String schedule, Course course, Lecturer lecturer, Semester semester, int studentCount) {
        this.id = id;
        this.code = code;
        this.room = room;
        this.schedule = schedule;
        this.course = course;
        this.lecturer = lecturer;
        this.semester = semester;
        this.studentCount = studentCount;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getRoom() {
        return room;
    }

    public void setRoom(String room) {
        this.room = room;
    }

    public String getSchedule() {
        return schedule;
    }

    public void setSchedule(String schedule) {
        this.schedule = schedule;
    }

    public Course getCourse() {
        return course;
    }

    public void setCourse(Course course) {
        this.course = course;
    }

    public Lecturer getLecturer() {
        return lecturer;
    }

    public void setLecturer(Lecturer lecturer) {
        this.lecturer = lecturer;
    }

    public Semester getSemester() {
        return semester;
    }

    public void setSemester(Semester semester) {
        this.semester = semester;
    }

    public int getStudentCount() {
        return studentCount;
    }

    public void setStudentCount(int studentCount) {
        this.studentCount = studentCount;
    }

    @Override
    public String toString() {
        return "Classes{" + "id=" + id + ", code=" + code + ", room=" + room + ", schedule=" + schedule + ", course=" + course + ", lecturer=" + lecturer + ", semester=" + semester + ", studentCount=" + studentCount + '}';
    }

    
    
    
}
