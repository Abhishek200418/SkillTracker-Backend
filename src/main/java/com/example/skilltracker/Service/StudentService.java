package com.example.skilltracker.Service;


import com.example.skilltracker.Model.Student;
import com.example.skilltracker.Repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    @Autowired
    private StudentRepo repo;
    public void addStudent(Student student){
        repo.save(student);
    }
    public List<Student> getfulldetails(){
        return repo.findAll();
    }


}
