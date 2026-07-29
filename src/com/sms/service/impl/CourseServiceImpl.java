package com.sms.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.sms.model.Course;
import com.sms.service.CourseService;

public class CourseServiceImpl implements CourseService {

	Scanner sc = new Scanner(System.in);

	List<Course> addCourses = new ArrayList<Course>();

	@Override
	public void addCourseInfo() {
		// TODO Auto-generated method stub

		System.out.println("Enter Course Id");
		int cid = sc.nextInt();
		System.out.println("Enter Course Name");
		String cname = sc.next();
		System.out.println("Enter Course Duration");
		String duration = sc.next();
		System.out.println("Enter Course Fee");
		double cfee = sc.nextDouble();

		Course c = new Course(cid, cname, duration, cfee);
		addCourses.add(c);
		System.out.println("Course information added Successfully");
	}

	@Override
	public List<Course> viewCourseInfo() {
		// TODO Auto-generated method stub
		return addCourses;
	}

	@Override
	public Course viewCourse(int cid) {
		// TODO Auto-generated method stub
		for (Course c : addCourses) {
			if (c.getCid() == cid)
				return c;
		}
		return null;
	}

}
