package com.marcioviniciuss.springcurso.controllers;


import com.marcioviniciuss.springcurso.entities.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/users")
public class UserController {

    @GetMapping
    public ResponseEntity<User> findAll () {
        User u = new User();
        return ResponseEntity.ok().body(u);
    }
}
