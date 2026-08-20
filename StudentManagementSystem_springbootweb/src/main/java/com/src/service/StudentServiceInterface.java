package com.src.service;

import java.util.ArrayList;



import com.src.model.Student;


public interface StudentServiceInterface { // 100% abstraction
	
	
	ArrayList<Student> students = new ArrayList();
	public int addStudent(Student s);
	public int deleteStudent(Student s);
	public int updateStudent(Student s);
	public Student display(int id);
	public ArrayList<Student> display();
	public int totalNoOfStudents();
	

}


