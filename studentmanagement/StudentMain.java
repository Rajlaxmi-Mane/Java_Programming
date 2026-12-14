package com.studentmanagement;

import java.util.Scanner;

public class StudentMain {
	public static void main(String[] args) {
		StudentService student = new StudentManagement();
		Scanner sc = new Scanner(System.in);
		int choice;
		int id;
		String name;
		String email;
		double marks;

		do {
			System.out.println("!!!!!!!!!Student Managemnet Application!!!!!!!!");
			System.out.println("1 - Add New Student");
			System.out.println("2 - Remove Student");
			System.out.println("3 - Display All Students");
			System.out.println("4 - Get Details Of A Single Student");
			System.out.println("5 - Sort Students");
			System.out.println("6 - Exit");
			System.out.println("Enter your choice");
			choice = sc.nextInt();
			
			switch (choice) {
			case 1:
				System.out.println("Enter Student id ");
				id = sc.nextInt();
				System.out.println("Enter Student name ");
				name = sc.next();
				System.out.println("Enter Student email ");
				email = sc.next();
				System.out.println("Enter Student marks ");
				marks = sc.nextDouble();
				student.addStudent(new Student(id, name, marks, email));
				break;
			case 2:
				System.out.println("Enter Student id ");
				id = sc.nextInt();
				student.removeStudent(id);
				break;
			case 3:
				student.getAllStudent();
				break;
			case 4:
				System.out.println("Enter Student name ");
				name = sc.next();
				student.getStudent(name);
				break;
			case 5:
				student.SortByMarks();
				break;
			case 6:
				System.out.println("Thank You!!!");
				return;
			default:
				System.out.println("Enter valid choice!!!");
			}
		}while(choice != 6);
	}

}
