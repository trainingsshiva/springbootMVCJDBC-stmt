package com.src.dao;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.src.model.Student;

@Repository
public class StudentDaoImplementation implements StudentDaoInterface {

	@Autowired
	private JdbcTemplate jdbctemplate;
	
	public JdbcTemplate getJdbctemplate() {
		return jdbctemplate;
	}

	public void setJdbctemplate(JdbcTemplate jdbctemplate) {
		this.jdbctemplate = jdbctemplate;
	}
    
    @Override
    public int addStudent(Student s) {
    	
    	String query = "insert into student values("+s.getStdid()+",'"+s.getStdname()+"',"+s.getStdmobno()+",'"+s.getStdemailid()+"',"+s.getStdm1marks()+","+s.getStdm2marks()+","+s.getStdm3marks()+","+s.getStdtotalmarkssecured()+","+s.getStdpercentage()+",'"+s.getStdgrade()+"')";
    	
		return jdbctemplate.update(query);
    }

    @Override
    public int deleteStudent(Student s) {

    	
    	String query = "delete from student where stdid="+s.getStdid();
       

    	
 		return jdbctemplate.update(query);
    }

    @Override
    public int updateStudent(Student s) {

    	
    	String query = "update student set stdname ='"+s.getStdname()+"',stdmobno="+s.getStdmobno()+",stdemailid='"+s.getStdemailid()+"',stdm1marks="+s.getStdm1marks()+",stdm2marks="+s.getStdm2marks()+",stdm3marks="+s.getStdm3marks()+",stdtotalmarkssecured="+s.getStdtotalmarkssecured()+",stdpercentage="+s.getStdpercentage()+",stdgrade='"+s.getStdgrade()+"' where stdid="+s.getStdid();
    	
		return jdbctemplate.update(query);
    }

    @Override
    public Student display(int id) {

        String query = "SELECT * FROM student WHERE stdid = ?";

        return jdbctemplate.queryForObject(
            query,
            (rs, rowNum) -> new Student(
                rs.getInt(1),
                rs.getString(2),
                rs.getLong(3),
                rs.getString(4),
                rs.getInt(5),
                rs.getInt(6),
                rs.getInt(7)
            ),
            id
        );
    }

   
   
	@Override
    public ArrayList<Student> display() {

    	   	
    	String query = "SELECT * FROM student";

        return (ArrayList<Student>)jdbctemplate.query(query, (rs, rowNum) ->
            new Student(
                rs.getInt(1),
                rs.getString(2),
                rs.getLong(3),
                rs.getString(4),
                rs.getInt(5),
                rs.getInt(6),
                rs.getInt(7)
            )
        );
			
	

      
    }

    @Override
    public int totalNoOfStudents() {
    	
       
        return 0;
    }
}