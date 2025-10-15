package com.example.SMS.controller;

import com.example.SMS.entity.Student;
import com.example.SMS.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/students")
public class StudentController {


    @Autowired
   public  StudentService studentService;



    @GetMapping("/find-all")
    public ResponseEntity<List<Student>> getAllStudents() {
        List<Student> students = studentService.getAllStudents();
        if (students.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(students);    }


    @PostMapping("/create")
    public ResponseEntity<?> createStudent(@RequestBody Student student) {
        String email = student.getEmail().trim().toLowerCase();
        if (studentService.getStudentByEmail(email).isPresent()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body( "The student with the email:  already exists");
        }

        student.setEmail(email);
        Student savedStudent = studentService.saveStudent(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedStudent);
    }



    @PutMapping("/update/{studentId}")
    public ResponseEntity<?> updateStudent(@PathVariable Long studentId, @RequestBody Student updatedStudent) {

        // Existing student retrival
        Optional<Student> existingStudentOpt = studentService.getStudentById(studentId);
        if (existingStudentOpt.isEmpty()) {
            return ResponseEntity.badRequest().body("Student not found");
        }

        Student existingStudent = existingStudentOpt.get();

        // Update fields
        existingStudent.setFirstName(updatedStudent.getFirstName());
        existingStudent.setLastName(updatedStudent.getLastName());
        existingStudent.setPhoneNumber(updatedStudent.getPhoneNumber());

        // Update email only if changed
        String newEmail = updatedStudent.getEmail().trim().toLowerCase();
        if (!newEmail.equals(existingStudent.getEmail().toLowerCase())) {
            Optional<Student> studentWithSameEmailOpt = studentService.getStudentByEmail(newEmail);
            if (studentWithSameEmailOpt.isPresent() && !studentWithSameEmailOpt.get().getId().equals(studentId)) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body("The student with the given email  already exists");
            }
            existingStudent.setEmail(newEmail);
        }

        // Save changes
        Student savedStudent = studentService.saveStudent(existingStudent);

        return ResponseEntity.ok(savedStudent);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable Long id) {
        Optional<Student> existingStudent = studentService.getStudentById(id);
        if (existingStudent.isEmpty()) {
            return ResponseEntity.badRequest().body("Student not found");
        }

        studentService.deleteStudent(id);
        return ResponseEntity.ok("Student deleted successfully");
    }
}
