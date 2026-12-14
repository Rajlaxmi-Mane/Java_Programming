package com.studentmanagement;

import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;

public class StudentManagement implements StudentService {
	LinkedList<Student> students = new LinkedList();

	@Override
	public void addStudent(Student s) {
		for (Student stud : students) {
			if (stud.getId() == s.getId()) {
				System.out.println("Student Id already exist!!");
				return;
			}
		}
		if(s.getId() <= 0) {
			System.out.println("Invalid Id");
			return;
		}
		if(s.getName() == null) {
			System.out.println("Name  cannot be null");
			return;
		}
		if(s.getMarks() <= 0) {
			System.out.println("Marks should be more than 0");
			return;
		}
		students.add(s);
		System.out.println("Student added successfully!!");
	}

	@Override
	public void removeStudent(int id) {
		for (Student stud : students) {
			if (stud.getId() == id) {
				students.remove(stud);
				System.out.println("Student removed");
				return;
			}
			System.out.println("Student not found");
		}
	}

	@Override
	public Student getStudent(String name) {
		for (Student stud : students) {
			if (stud.getName().equalsIgnoreCase(name)) {
				System.out.println(stud);
				return stud;
			}
		}
		System.out.println("Student not found!!");
		return null;
	}

	@Override
	public void getAllStudent() {
		for (Student stud : students) {
			System.out.println(stud);
		}
	}

	@Override
	public void SortByMarks() {
		Collections.sort(students, new sortByMarks());
		System.out.println(students);
	}
}

class sortByName implements Comparator<Student> {

	@Override
	public int compare(Student o1, Student o2) {
		return o1.getName().compareToIgnoreCase(o2.getName());
	}
}

class sortByMarks implements Comparator<Student> {

	@Override
	public int compare(Student o1, Student o2) {
		if (o1.getMarks() > o2.getMarks()) {
			return 1;
		} else if (o1.getMarks() < o2.getMarks()) {
			return -1;
		} else
			return 0;
	}

}