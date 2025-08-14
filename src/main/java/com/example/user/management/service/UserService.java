package com.example.user.management.service;

import com.example.user.management.model.UserDetails;
import com.example.user.management.repository.UserDetailRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService implements IUserService {

    private static final Logger LOGGER = LoggerFactory.getLogger(UserService.class);

    @Autowired
    private UserDetailRepository userDetailRepository;

    @Override
    public List<UserDetails> getAllUserDetails() {
        LOGGER.info("Fetching all user details");
        return userDetailRepository.findAll();
    }
}
