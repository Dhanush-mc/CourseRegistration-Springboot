package com.example.CourseRegister.in.springBoot.repository;

import com.example.CourseRegister.in.springBoot.model.courseRegistry;
import org.springframework.data.jpa.repository.JpaRepository;

public interface courseRegRepo extends JpaRepository<courseRegistry , Integer> {

}
