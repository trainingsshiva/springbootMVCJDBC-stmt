package com.src.model;

import java.io.Serializable;
import java.util.Objects;

public class Student implements Serializable {
	
	//instance variable
	private int stdid;
	private String stdname;
	private long stdmobno;
	private String stdemailid;
	private int stdm1marks,stdm2marks,stdm3marks,stdtotalmarkssecured;
	private double stdpercentage;
	private char stdgrade;
	
	//static variable
	public static int totalnostudents;
	private static final int totalmarks=300;
	
	
	
	public Student()
	{
		
	}		

	@Override
	public String toString() {
		return "Student [stdid=" + stdid + ", stdname=" + stdname + ", stdmobno=" + stdmobno + ", stdemailid="
				+ stdemailid + ", stdm1marks=" + stdm1marks + ", stdm2marks=" + stdm2marks + ", stdm3marks="
				+ stdm3marks + ", stdtotalmarkssecured=" + stdtotalmarkssecured + ", stdpercentage=" + stdpercentage
				+ ", stdgrade=" + stdgrade + "]";
	}

	public Student(int stdid)
	{
		this.stdid = stdid;
	}	
	
	public Student(String stdname)
	{
		this.stdname = stdname;
	}
	
	public Student(int stdid, String stdname, long stdmobno, String stdemailid, int stdm1marks, int stdm2marks,
			int stdm3marks) {
		
		this.stdid = stdid;
		this.stdname = stdname;
		this.stdmobno = stdmobno;
		this.stdemailid = stdemailid;
		this.stdm1marks = stdm1marks;
		this.stdm2marks = stdm2marks;
		this.stdm3marks = stdm3marks;
		this.stdtotalmarkssecured = calcTotalMarksSecured();
		this.stdpercentage = calcPercentage(this.stdtotalmarkssecured);
		assignGrade(this.stdpercentage);
		
	}
	
	public int getStdid() {
		return stdid;
	}

	public void setStdid(int stdid) {
		this.stdid = stdid;
	}

	public String getStdname() {
		return stdname;
	}

	public void setStdname(String stdname) {
		this.stdname = stdname;
	}

	public long getStdmobno() {
		return stdmobno;
	}

	public void setStdmobno(long stdmobno) {
		this.stdmobno = stdmobno;
	}

	public String getStdemailid() {
		return stdemailid;
	}

	public void setStdemailid(String stdemailid) {
		this.stdemailid = stdemailid;
	}

	public int getStdm1marks() {
		return stdm1marks;
	}

	public void setStdm1marks(int stdm1marks) {
		this.stdm1marks = stdm1marks;
	}

	public int getStdm2marks() {
		return stdm2marks;
	}

	public void setStdm2marks(int stdm2marks) {
		this.stdm2marks = stdm2marks;
	}

	public int getStdm3marks() {
		return stdm3marks;
	}

	public void setStdm3marks(int stdm3marks) {
		this.stdm3marks = stdm3marks;
	}

	public int getStdtotalmarkssecured() {
		return stdtotalmarkssecured;
	}

	public void setStdtotalmarkssecured(int stdtotalmarkssecured) {
		this.stdtotalmarkssecured = stdtotalmarkssecured;
	}

	public double getStdpercentage() {
		return stdpercentage;
	}

	public void setStdpercentage(double stdpercentage) {
		this.stdpercentage = stdpercentage;
	}

	public char getStdgrade() {
		return stdgrade;
	}

	public void setStdgrade(char stdgrade) {
		this.stdgrade = stdgrade;
	}

	public void display() // type -1
	{
		System.out.println("Student [stdid=" + stdid + ", stdname=" + stdname + ", stdmobno=" + stdmobno + ", stdemailid="
				+ stdemailid + ", stdm1marks=" + stdm1marks + ", stdm2marks=" + stdm2marks + ", stdm3marks="
				+ stdm3marks + ", stdtotalmarkssecured=" + stdtotalmarkssecured + ", stdpercentage=" + stdpercentage
				+ ", stdgrade=" + stdgrade + "]");
	}
	
	public void display(int id) // type -1
	{
		System.out.println("Student [stdid=" + id + ", stdname=" + stdname + ", stdmobno=" + stdmobno + ", stdemailid="
				+ stdemailid + ", stdm1marks=" + stdm1marks + ", stdm2marks=" + stdm2marks + ", stdm3marks="
				+ stdm3marks + ", stdtotalmarkssecured=" + stdtotalmarkssecured + ", stdpercentage=" + stdpercentage
				+ ", stdgrade=" + stdgrade + "]");
	}
	
	public static void incTotalNoOfStudents() // type -1
	{
		
		totalnostudents++;
	}
	
	public static void decTotalNoOfStudents()
	{
		totalnostudents--;
	}
	
	public int calcTotalMarksSecured() // type - 3
	{
		return stdm1marks + stdm2marks + stdm3marks;
	}

	public double calcPercentage(int total) // type - 4
	{
		return (double)total /(double)totalmarks *100; 
	}
	
	
	public void assignGrade(double percentage) // type -2 
	{
		if(percentage > 75) {
			
			stdgrade = 'A';
		}
		else if(percentage > 65 && percentage <=75)
		{
			stdgrade = 'B';
		}
		else if(percentage > 55 && percentage <=65)
		{
			stdgrade = 'C';
		}
		else if(percentage > 45 && percentage <=55)
		{
			stdgrade = 'D';
		}
		else if(percentage > 35 && percentage <=45)
		{
			stdgrade = 'E';
		}
		else
		{
			stdgrade = 'F';
		}
		
		
	}

	@Override
	public int hashCode() {
		return stdid;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Student other = (Student) obj;
		return Objects.equals(stdemailid, other.stdemailid) && stdgrade == other.stdgrade && stdid == other.stdid
				&& stdm1marks == other.stdm1marks && stdm2marks == other.stdm2marks && stdm3marks == other.stdm3marks
				&& stdmobno == other.stdmobno && Objects.equals(stdname, other.stdname)
				&& Double.doubleToLongBits(stdpercentage) == Double.doubleToLongBits(other.stdpercentage)
				&& stdtotalmarkssecured == other.stdtotalmarkssecured;
	}
	
	
	
	
	


}
