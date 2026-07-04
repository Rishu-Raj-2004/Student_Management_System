package com.example.Student_Management_System.model;

import jakarta.persistence.*;

@Entity
@Table(name = "hostelstudent")
public class Student {

    @Id
    @GeneratedValue
    private int id;
    @Column
    private String name;
    @Column
    private double hostel_fee;
    @Column
    private String gender;
    @Column
    private String food_type;
    @Column
    private String roll_no;

    // Constructors

    public Student() {

    }
    public Student(int id, String name, double hostel_fee, String gender, String food_type, String roll_no) {
        this.id = id;
        this.name = name;
        this.hostel_fee = hostel_fee;
        this.gender = gender;
        this.food_type = food_type;
        this.roll_no = roll_no;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getGender() {
        return gender;
    }

    public double getHostel_fee() {
        return hostel_fee;
    }

    public String getFood_type() {
        return food_type;
    }

    public String getRoll_no() {
        return roll_no;
    }



    // Getters



}
