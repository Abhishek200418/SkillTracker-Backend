package com.example.skilltracker.Repository;

import com.example.skilltracker.Model.Skills;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SkillsRepo extends JpaRepository<Skills,Integer> {

}
