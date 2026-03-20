package com.example.skilltracker.Service;

import com.example.skilltracker.Model.StudentSkill;
import com.example.skilltracker.Repository.StudentSkillrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
@Service
public class StudentSkillService {
    @Autowired
    private StudentSkillrepo repo;

    public void assignSkillToStudent(StudentSkill studentSkill){

        repo.save(studentSkill);
    }
    public List<StudentSkill> getStudentSkills(){

        return repo.findAll();
    }
    public void updateSkilllevel(StudentSkill studentSkill)
    {

        repo.save(studentSkill);
    }
    public StudentSkill getStudentbyid(int id){
        return repo.findById(id).orElse(null);
    }
}
