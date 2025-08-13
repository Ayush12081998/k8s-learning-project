package com.example.user.management.service;

import com.example.user.management.model.UserDetails;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService implements IUserService {

    @Override
    public List<UserDetails> getAllUserDetails() {
        return List.of(new UserDetails("Ayush Kumar",101l),
                new UserDetails("Shiv Tiwari",102l)
        );
    }
}
