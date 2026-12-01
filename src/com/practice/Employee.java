package com.practice;

import java.io.Serializable;

public class Employee implements Serializable{
	
	  private static final long serialVersionUID = 1L;
	  
	  int empId;
	  String empName;
	  String dept;
	  double salary;
	  
	  public Employee(int empId, String empName,  String dept, double salary) {
		  
		  this.empId = empId;
		  this.empName = empName;
		  this.dept = dept;
		  this.salary = salary;
		  
	  }
	  
	  public void display() {
		  
		  System.out.println("----Employee Details----");
		  System.out.println();
		  
		  System.out.println("Employee ID : "+empId);
		  System.out.println("Empoyee Name : "+empName);
		  System.out.println("Department : "+dept);
		  System.out.println("Salary per month : "+salary);
		  
	  }
	

}
