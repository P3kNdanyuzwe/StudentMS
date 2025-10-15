package com.example.SMS.service;

import com.example.SMS.entity.Course;
import com.example.SMS.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class CourseServiceImpl implements CourseService{

    @Autowired
    CourseRepository courseRepository;


    @Override
    public Course createCourse(Course course) {

        return courseRepository.save(course);
    }

    @Override
    public List<Course> getAllCourses() {

        return courseRepository.findAll();
    }

    @Override
    public Course getCourseById(int id) {
        return courseRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteCourseById(int id) {
        courseRepository.deleteById(id);
    }
}
