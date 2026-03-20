package com.example.skilltracker.Service;

import com.example.skilltracker.Model.Skills;
import com.example.skilltracker.Repository.SkillsRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SkillService {
    @Autowired
    private SkillsRepo repo;

    public void addSkills(Skills skills){
        repo.save(skills);
    }
    public List<Skills> getAllSkills(){
        return repo.findAll();
    }

}
