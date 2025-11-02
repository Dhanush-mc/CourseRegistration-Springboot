package com.example.CourseRegister.in.springBoot.service;

import com.example.CourseRegister.in.springBoot.model.Course;
import com.example.CourseRegister.in.springBoot.model.courseRegistry;
import com.example.CourseRegister.in.springBoot.repository.courseRegRepo;
import com.example.CourseRegister.in.springBoot.repository.courseRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class courseService {
    @Autowired
    courseRepo courseRepo ;

    @Autowired
    courseRegRepo courseRegRepo ;

    public List<Course> allcourses() {
        return courseRepo.findAll();
    }

    public List<courseRegistry> regStudents() {
        return courseRegRepo.findAll();
    }

    public void courseRegister(String name, String emailId, String courseName) {
        courseRegistry courseRegistry = new courseRegistry(name,emailId,courseName) ;
        courseRegRepo.save(courseRegistry) ;
      //  courseRegRepo.save();
    }
}
