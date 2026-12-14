package com.studentmanagement;

public interface StudentService {
     public abstract void addStudent(Student s);
     
     public abstract void removeStudent(int id);
     
     public abstract Student getStudent(String name);
     
     public abstract void getAllStudent();
     
     public abstract void SortByMarks();
}
