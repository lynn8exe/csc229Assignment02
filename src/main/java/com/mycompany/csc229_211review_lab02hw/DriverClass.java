package com.mycompany.csc229_211review_lab02hw;

/**
 *
 * @author Adrianna Lambert
 */

import java.util.Scanner;

public class DriverClass {

    public static void main(String[] args) {

        // ToDo 5: Fix the error
        // ToDo 6: Fix the constructor of Student class
        // cast 20 to short because person class needs short not int
        Student std1 = new Student("James", (short) 20);


        // ToDo 7: Add a toString method for Student class
        // (Done in Student.java)


        // ToDo 8: Set the gpa of the student using the scanner and user input and then print the output.
        Scanner sc = new Scanner(System.in); // make scanner object
        System.out.print("Enter GPA for James: "); // ask user for number
        double inputGpa = sc.nextDouble(); // read typed decimal number

        std1.setGpa(inputGpa); // save typed number into student object
        System.out.println(std1); // print student info using toString


        // ToDo 9: add comments and explain your code

        // ToDo 10: submit using a pull request.
    }
}