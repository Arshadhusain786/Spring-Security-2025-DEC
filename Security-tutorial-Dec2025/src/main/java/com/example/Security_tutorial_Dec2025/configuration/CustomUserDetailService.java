package com.example.Security_tutorial_Dec2025.configuration;

import com.example.Security_tutorial_Dec2025.Repository.CollegeRepo;
import com.example.Security_tutorial_Dec2025.model.Person;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

public class CustomUserDetailService implements UserDetailsService
{
    @Autowired
    CollegeRepo collegeRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Person p = collegeRepo.findByUsername(username);
        if(p==null)
        {
            throw  new UsernameNotFoundException("Invalid username");
        }
        return new CustomUserDetails(p);

    }
}
