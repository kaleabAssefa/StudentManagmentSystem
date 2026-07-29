package com.sms.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.sms.model.Student;
import com.sms.service.StudentService;

public class StudentServiceImpl implements StudentService {

	Scanner sc = new Scanner(System.in);

	List<Student> addStudents = new ArrayList<Student>();

	@Override
	public void addStudenInfo() {
		// TODO Auto-generated method stub

		System.out.println("Enter Student Number");
		int sno = sc.nextInt();
		System.out.println("Enter Student name");
		String sname = sc.next();
		System.out.println("Enter Student email");
		String email = sc.next();
		System.out.println("Enter Student mobileNumber");
		String mobileNumber = sc.next();
		System.out.println("Enter Student gender");
		String gender = sc.next();
		System.out.println("Enter Student city");
		String city = sc.next();
		Student stu = new Student(sno, sname, email, mobileNumber, gender, city);
		addStudents.add(stu);

		System.out.println("Student Record inserted");

	}

	@Override
	public List<Student> viewStudentInfo() {
		// TODO Auto-generated method stub
		return addStudents;
	}

	@Override
	public Student viewStudent(int sno) {
		// TODO Auto-generated method stub

		for (Student s : addStudents) {
			if (s.getSno() == sno)
				return s;
		}

		return null;
	}

	@Override
	public void deleteStudent(int sno) {
		// TODO Auto-generated method stub
		int k = 0;
		for (Student s : addStudents) {
			if (s.getSno() == sno) {
				addStudents.remove(s);
				k++;
				break;
			}
		}
		if (k == 1)
			System.out.println("Record is Deleted Successfully");
		else
			System.out.println("Record doest not exist");

	}

	@Override
	public void updateStudent(int sno) {
		// TODO Auto-generated method stub

		for (Student s : addStudents) {
			if (s.getSno() == sno)

			{
				System.out.println("Do you want update 1)sname   2)email");
				int choice = sc.nextInt();
				switch (choice) {
				case 1:
					System.out.println("Enter Student Name");
					s.setSname(sc.next());
					break;
				case 2:
					System.out.println("Enter Student Email");
					s.setEmail(sc.next());
					break;
				default:
					System.out.println("Choose 1 to 2 between");

				}
			}
		}

	}

}
