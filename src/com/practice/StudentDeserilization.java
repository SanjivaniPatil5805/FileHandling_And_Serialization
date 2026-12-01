package com.practice;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.Scanner;

public class StudentDeserilization {

	public static void main(String[] args) throws IOException, ClassNotFoundException {

		FileInputStream file = new FileInputStream("C:/Java workspace/Core java/StudentsData.txt");

		ObjectInputStream obj = new ObjectInputStream(file);

		Student[] students = (Student[]) obj.readObject();

		for(int i = 0; i < students.length ; i++) {
			
			students[i].display();	
			System.out.println();
			
		}
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter student roll Number : ");
		int searchRoll = sc.nextInt();
		
		boolean found = false;
		
		for(int i = 0; i < students.length; i++) {

		    if(students[i].rollNo == searchRoll) {

		        System.out.println("Student Found!");
		        students[i].display();

		        found = true;
		        break;
		    }
		}
		
		if(!found) {
		    System.out.println("Student Not Found!");
		}
		
		sc.close();
		obj.close();
		file.close();
	}

}
