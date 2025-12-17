package com.example.Security_tutorial_Dec2025.Repository;

import com.example.Security_tutorial_Dec2025.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CollegeRepo extends JpaRepository<Person, Integer>
{
     Person findByUsername(String username);
}
