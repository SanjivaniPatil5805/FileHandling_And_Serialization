package com.practice;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.Scanner;

public class EmployeeSerialization {
	
	public static void main(String[] args) throws IOException {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Employee ID : ");
		int empId = sc.nextInt();
		
		sc.nextLine();
		
		System.out.println("Enter Employee Name : ");
		String name = sc.nextLine();
		
		System.out.println("Enter Employee Dept : ");
		String dept = sc.nextLine();
		
		System.out.println("Ente salary : ");
		double salary = sc.nextDouble();
		
		Employee emp = new Employee(empId, name, dept, salary);
		
		FileOutputStream file = new FileOutputStream("C:/Java workspace/Core java/EmployeeData.dat");
		
		ObjectOutputStream obj = new ObjectOutputStream(file);

		obj.writeObject(emp);
		
		System.out.println("Employee details saved successfully...!");
		
		sc.close();
		obj.close();
		file.close();
		
		
	}

}
