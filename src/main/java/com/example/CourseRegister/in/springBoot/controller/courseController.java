package com.example.CourseRegister.in.springBoot.controller;

import com.example.CourseRegister.in.springBoot.model.Course;
import com.example.CourseRegister.in.springBoot.model.courseRegistry;
import com.example.CourseRegister.in.springBoot.service.courseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://192.168.133.66:5502")
public class courseController {

    @Autowired
    courseService courseService;

    @GetMapping("/courses")
    public List<Course> allcourses()
    {
        return courseService.allcourses();
    }
    @GetMapping("/courses/enrolled")
    public List<courseRegistry> regStudents()
    {
        return courseService.regStudents();
    }
    @PostMapping("/courses/register")
    public String courseRegister(@RequestParam String name ,
                                 @RequestParam String emailId ,
                                 @RequestParam String courseName)
    {
        courseService.courseRegister(name,emailId,courseName);
        return "congrats " + name + " you registered for " + courseName +" !!!!" ;
    }


}
