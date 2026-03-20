package com.example.skilltracker.Repository;

import com.example.skilltracker.Model.StudentSkill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentSkillrepo extends JpaRepository<StudentSkill,Integer> {

}
