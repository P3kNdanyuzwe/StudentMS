package com.example.SMS.service;

import com.example.SMS.entity.Course;
import org.springframework.stereotype.Service;

import java.util.List;



public interface CourseService {
    Course createCourse(Course course);
    List<Course> getAllCourses();
    Course getCourseById(int id);
    void deleteCourseById(int id);
}
