package com.sms.student_management.service;

import com.sms.student_management.entity.User;
import com.sms.student_management.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository repo;
    private final PasswordEncoder encoder;

    public UserService(UserRepository repo,PasswordEncoder encoder){
        this.repo=repo;
        this.encoder=encoder;
    }

    public User register(String username,String password){

        User user=new User(
                username,
                encoder.encode(password),
                "ROLE_USER"
        );

        return repo.save(user);
    }
}