package com.practice;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class StudentSerilization {

	public static void main(String[] args) throws IOException {

		Student[] students = new Student[5];
		
		students[0] = new Student(101, "Rahul", 20, "BSC CS", 85.5);
		students[1] = new Student(102, "Priya", 21, "BCA", 90.0);
		students[2] = new Student(103, "Amit", 20, "BBA", 75.5);
		students[3] = new Student(104, "Sneha", 22, "BSC CS", 88.0);
		students[4] = new Student(105, "Rohit", 21, "BCA", 79.5);
		

		FileOutputStream file = new FileOutputStream("C:/Java workspace/Core java/StudentsData.txt");

		ObjectOutputStream obj = new ObjectOutputStream(file);

		obj.writeObject(students);
		
		System.out.println("File generated successfully...!");

		obj.close();
		file.close();

	}

}
