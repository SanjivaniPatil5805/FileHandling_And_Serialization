package com.practice;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class EmployeeDeserialization {
	
	public static void main(String[] args) throws IOException, ClassNotFoundException {
		
		FileInputStream file = new FileInputStream("C:/Java workspace/Core java/EmployeeData.dat");

		ObjectInputStream obj = new ObjectInputStream(file);

		Employee emp = (Employee) obj.readObject();
		
		emp.display();
		
		double annualSalary = emp.salary * 12;
		
		System.out.println("Annual Salary = "+annualSalary);
		
		obj.close();
		file.close();
		
		
	}
}
