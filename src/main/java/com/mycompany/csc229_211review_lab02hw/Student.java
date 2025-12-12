package com.mycompany.csc229_211review_lab02hw;

/**
 *
 * @author Adrianna Lambert
 */

// ToDo 1: Make this class a child of Person
public class Student extends Person { // extends means student inherits from person


    // ToDo 3: Add a field for GPA and create setter and getter
    private double gpa; // variable to store decimal number for grades

    public double getGpa() {
        return gpa; // allows other classes to see gpa
    }

    public void setGpa(double gpa) {
        this.gpa = gpa; // allows other classes to change gpa
    }


    // ToDo 2: Fix the resulting errors
    public Student(String name, short age) {
        super(name, age); // super sends name and age to parent person class
    }

    @Override
    public String getAddress() {
        return ""; // empty because we dont need address right now
    }

    @Override
    public void setAddress(String address) {
        // empty implementation required by abstract parent
    }


    // ToDo 7: Add a toString method for Student class
    @Override
    public String toString() {
        // returns string with all student info
        return "Name: " + getName() + ", Age: " + getAge() + ", GPA: " + gpa;
    }


}