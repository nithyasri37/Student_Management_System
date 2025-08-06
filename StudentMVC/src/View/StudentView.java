package View;

import Model.Student;

public class StudentView {
    public void printStudentDetails1(Student student) {
        System.out.println("\n--- Student Details ---");
        System.out.println("Name       : " + student.getName());
        System.out.println("Roll No    : " + student.getRollNo());
        System.out.println("Email      : " + student.getEmail());
        System.out.println("Phone No   : " + student.getPhoneNumber());
    }

    public void printNotFound(String rollNo) {
        System.out.println("No student found with Roll No: " + rollNo);
    }

	public void printStudentDetails(Student student) {
		// TODO Auto-generated method stub
		
	}
}
