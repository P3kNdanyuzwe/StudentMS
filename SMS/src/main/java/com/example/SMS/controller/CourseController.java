package com.example.SMS.controller;


import com.example.SMS.entity.Course;
import com.example.SMS.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/course")
@RestController
public class CourseController {

    //@PostMapping vs @GetMapping vs @DeleteMapping vs @RequestMapping
    //@RequestMapping is used to define the mapping of the controller
    //@PostMapping is used to create new resource
    //@GetMapping is used to retrieve a resource
    //@PutMapping is used to update a resource
    //@DeleteMapping is used to delete a resource

    @Autowired
    public CourseService courseService;



    @PostMapping("/create")
    public ResponseEntity<?> createCourse(@RequestBody Course course){
        Course newCourse= courseService.createCourse(course);
        if(newCourse != null){
            return ResponseEntity.ok(newCourse);
        }
        else{
            return ResponseEntity.badRequest().body("An Error Occurred");
        }


    }


    @GetMapping("/find-all")
    public ResponseEntity<?> getAllCourses(){
        if(courseService.getAllCourses() != null){
            return ResponseEntity.ok(courseService.getAllCourses());
        }else {
            return ResponseEntity.badRequest().body("An error Occurred");
        }
    }



    @PutMapping("/update/{courseId}")
    public ResponseEntity<?> updateCourse(@PathVariable int courseId, @RequestBody Course course){
        Course currentCourse= courseService.getCourseById(courseId);
        if (currentCourse == null){
            return ResponseEntity.badRequest().body("Course not found");
        }
        currentCourse.setTitle(course.getTitle());
        currentCourse.setCredits(course.getCredits());

        Course updatedCourse = courseService.createCourse(currentCourse);
        if (updatedCourse != null ){
            return ResponseEntity.ok(updatedCourse);
        }
        else {
            return ResponseEntity.badRequest().body("An error Occurred");

        }

    }





    @DeleteMapping("/delete/{courseId}")
    public ResponseEntity<?> deleteCourse(@PathVariable int courseId){
        Course currentCourse = courseService.getCourseById(courseId);
        if (currentCourse == null){
            return ResponseEntity.badRequest().body("Course not found");
        }
        courseService.deleteCourseById(courseId);
        return ResponseEntity.ok("Course deleted successfully");
    }



}
