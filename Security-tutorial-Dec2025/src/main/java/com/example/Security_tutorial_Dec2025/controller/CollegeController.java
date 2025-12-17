package com.example.Security_tutorial_Dec2025.controller;

import com.example.Security_tutorial_Dec2025.model.Person;
import com.example.Security_tutorial_Dec2025.service.CollegeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.Period;

@RestController
public class CollegeController
{
    @Autowired
    private CollegeService collegeService;

    @GetMapping("/home")
    public String home()
    {
        return "home page is here";
    }
    @GetMapping("/student")
    public String student()
    {
        return "Student page is here";
    }
    @GetMapping("/admin")
    public String admin()
    {
        return "admin page is here";
    }
    @PostMapping("/signup")
    public String addPerson(@RequestBody Person person)
    {
        return collegeService.addPerson(person);
    }


}
