package com.src.dao;

import java.util.ArrayList;

import com.src.model.Student;

public interface StudentDaoInterface {

	public int addStudent(Student s);
	public int deleteStudent(Student s);
	public int updateStudent(Student s);
	public Student display(int id);
	public ArrayList<Student> display();
	public int totalNoOfStudents();
}
