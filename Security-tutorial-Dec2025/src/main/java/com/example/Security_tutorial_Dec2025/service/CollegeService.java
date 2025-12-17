package com.example.Security_tutorial_Dec2025.service;

import com.example.Security_tutorial_Dec2025.Repository.CollegeRepo;
import com.example.Security_tutorial_Dec2025.model.Person;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class CollegeService
{
    @Autowired
    private CollegeRepo collegeRepo;
     PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public String addPerson(Person person)
    {
        person.setPassword(passwordEncoder.encode(person.getPassword()));
        person.setRoles("STUDENT");
        collegeRepo.save(person);
        return "person "+ person.getUsername()+ " saved successfully";
    }
}
