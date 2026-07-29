package com.sms;

import java.util.Scanner;

import com.sms.details.CourseDetails;
import com.sms.details.StudentDetails;

public class StudentClient {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
System.out.println("Student Management System");
		while (true) {
			System.out.println("=========================================");
			System.out.println("          1)Course                       ");
			System.out.println("          2)Student                       ");
			System.out.println("          3)Exit                       ");

			System.out.println("=========================================");

			System.out.println("Enter the choice");
			int choice = sc.nextInt();
			switch (choice) {
			case 1:
				CourseDetails details = new CourseDetails();
				details.courseMenuDetails();
				break;
			case 2:
				StudentDetails stuDetails = new StudentDetails();
				stuDetails.studentMenuDetails();
				break;
			case 3:
				System.out.println("Thx for using this App");
				System.exit(0);
			default:
				System.out.println("Choose 1 to 3 Between");
			}

		} // end of while
	}

}
