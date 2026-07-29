package com.sms.service;

import java.util.List;

import com.sms.model.Student;

public interface StudentService {

void addStudenInfo();
List<Student> viewStudentInfo();

Student viewStudent(int sno);
void deleteStudent(int sno);
void updateStudent(int sno);
}
