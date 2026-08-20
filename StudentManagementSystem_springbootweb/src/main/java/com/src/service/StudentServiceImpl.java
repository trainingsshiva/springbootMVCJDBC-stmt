package com.src.service;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.src.dao.StudentDaoInterface;
import com.src.model.Student;
@Service
public class StudentServiceImpl implements StudentServiceInterface{

	@Autowired
	StudentDaoInterface sdao;
	
	
	public StudentDaoInterface getSdao() {
		return sdao;
	}

	public void setSdao(StudentDaoInterface sdao) {
		this.sdao = sdao;
	}

	@Override
	public int addStudent(Student s) {		
				
		return sdao.addStudent(s);
	}

	@Override
	public int deleteStudent(Student s) {
		
		
		return sdao.deleteStudent(s);
	}

	@Override
	public int updateStudent(Student s) {
		
		
		
		return sdao.updateStudent(s);
	}

	@Override
	public Student display(int id) {
		
		
		return sdao.display(id);
	}

	@Override
	public ArrayList<Student> display() {
		
		return sdao.display();
	}

	@Override
	public int totalNoOfStudents() {
		
		return sdao.totalNoOfStudents();
	}

}
