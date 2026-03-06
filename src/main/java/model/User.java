/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Legion
 */
public class User {
    private int id;
    private String username;
    private String password;
    private String role;
    private Lecturer lecturer;

    public User() {
    }

    public User(String username, String password, String role, Lecturer lecturer) {
        this.username = username;
        this.password = password;
        this.role = role;
        this.lecturer = lecturer;
    }

    
     
    public User(int id, String username, String password, String role, Lecturer lecturer) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.role = role;
        this.lecturer = lecturer;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Lecturer getLecturer() {
        return lecturer;
    }

    public void setLecturer(Lecturer lecturer) {
        this.lecturer = lecturer;
    }

    @Override
    public String toString() {
        return "User{" + "id=" + id + ", username=" + username + ", password=" + password + ", role=" + role + ", lecturer=" + lecturer + '}';
    } 
    
}
