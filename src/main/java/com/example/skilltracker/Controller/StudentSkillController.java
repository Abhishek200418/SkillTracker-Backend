package com.example.skilltracker.Controller;

import com.example.skilltracker.Model.StudentSkill;
import com.example.skilltracker.Service.StudentSkillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentSkillController {
    @Autowired
    private StudentSkillService Service;

    @PostMapping("Student-Skills")
    public void assignskillstudent(@RequestBody StudentSkill studentSkill){
        Service.assignSkillToStudent(studentSkill);
    }
    @GetMapping("StudentSkillsDetails")
    public List<StudentSkill> getStudentsSkils(){
        return Service.getStudentSkills();
    }
    @PutMapping("UpdateStudent")
    public void updateSkilllevel(@RequestBody StudentSkill studentSkill){
        Service.updateSkilllevel(studentSkill);
    }
    @PostMapping("students/{id}")
    public StudentSkill getstudents(@PathVariable int id){
        return Service.getStudentbyid(id);
    }
}
