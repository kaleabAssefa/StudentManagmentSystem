package com.sms.service;

import java.util.List;

import com.sms.model.Course;

public interface CourseService {

void addCourseInfo();
List<Course> viewCourseInfo();
Course viewCourse(int cid);

}
