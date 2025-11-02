package com.example.CourseRegister.in.springBoot.repository;

import com.example.CourseRegister.in.springBoot.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface courseRepo extends JpaRepository<Course , String> {


}
