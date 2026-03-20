package com.example.skilltracker.Controller;

import com.example.skilltracker.Model.Skills;
import com.example.skilltracker.Service.SkillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class SkillController {
    @Autowired
    private SkillService Service;
    @PostMapping("skills")
    public void addskill(@RequestBody Skills skill){
        Service.addSkills(skill);
    }
    @GetMapping("skillset")
    public List<Skills> getfullskill(){
        return Service.getAllSkills();
    }
}
