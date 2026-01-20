package com.marcioviniciuss.springcurso.services;

import com.marcioviniciuss.springcurso.entities.User;
import com.marcioviniciuss.springcurso.repositories.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> findAll() {
        return userRepository.findAll();
    }
}

