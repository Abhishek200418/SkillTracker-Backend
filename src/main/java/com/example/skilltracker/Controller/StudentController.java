package com.example.skilltracker.Controller;

import com.example.skilltracker.Model.Student;
import com.example.skilltracker.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StudentController {
    @Autowired
    private StudentService Service;

    @PostMapping("Student")
    public void addstudent(@RequestBody Student student){
        Service.addStudent(student);
    }
    @GetMapping("StudentDetails")
    public List<Student> getstudentdetails(){
        return Service.getfulldetails();
    }
}
