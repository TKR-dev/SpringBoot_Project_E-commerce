package com.employee.management.controller;
import java.util.List;

import com.employee.management.dto.StudentRequest;
import com.employee.management.dto.StudentResponse;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.employee.management.model.Student;
import com.employee.management.service.StudentService;

@RestController
@RequestMapping("/api/v1/students")
public class StudentController {
    private final StudentService studentService;
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }
    @GetMapping
    public ResponseEntity<List<StudentResponse>> getStudents(){
        return ResponseEntity.ok(studentService.getAllStudent());
    }

    @PostMapping
    public ResponseEntity<String> addStudent(@RequestBody Student s){
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.addStudent(s));
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentResponse> getStudent(@PathVariable Long id){
        //return studentService.getStudent(id);
        StudentResponse response = studentService.getStudent(id);
        if(response==null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentResponse> updateStudent(
            @PathVariable Long id,
            @RequestBody StudentRequest s) {

        StudentResponse response = studentService.updateStudent(id,s);

        if (response == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(
                studentService.updateStudent(id, s)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id) {
        return ResponseEntity.ok(
                studentService.deleteStudent(id)
        );
    }

//     @PostMapping("/students")
//     public String addStudent(@RequestBody Student s){
//         students.add(s);
//         return "Students Added Successfully";
//     }
}
