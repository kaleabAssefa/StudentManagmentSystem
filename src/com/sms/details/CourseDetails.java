package com.sms.details;

import java.util.List;
import java.util.Scanner;

import com.sms.StudentClient;
import com.sms.model.Course;
import com.sms.service.impl.CourseServiceImpl;

public class CourseDetails {

	Scanner sc = new Scanner(System.in);
	CourseServiceImpl courseImpl = new CourseServiceImpl();

	public void courseMenuDetails() {
		while (true) {
			System.out.println("=====================================================");

			System.out.println("                   1)AddCourse                       ");
			System.out.println("                   2)ViewAllCourse                       ");
			System.out.println("                   3)viewCourse                       ");
			System.out.println("                   4)Back                       ");

			System.out.println("=====================================================");

			int choice = sc.nextInt();
			switch (choice) {
			case 1:
				courseImpl.addCourseInfo();
				courseMenuDetails();
				break;
			case 2:
				List<Course> viewCourseInfo = courseImpl.viewCourseInfo();
				System.out.println("Course information :");
				for (Course c : viewCourseInfo) {
					System.out.println(
							c.getCid() + "\t" + c.getCourseName() + "\t" + c.getDurantion() + "\t" + c.getFee());
				}

				break;
			case 3:
				System.out.println("Enter course id");
				Course c = courseImpl.viewCourse(sc.nextInt());
				System.out.println("Course information :");

				if (c != null)
					System.out.println(
							c.getCid() + "\t" + c.getCourseName() + "\t" + c.getDurantion() + "\t" + c.getFee());
				else
					System.out.println("course Id Doest not Exist");
				break;
			case 4:
				StudentClient.main(null);
				break;
			default:
				System.out.println("Choose 1 to 4 between");

			}// end of switch

		} // end of while loop
	}

}
