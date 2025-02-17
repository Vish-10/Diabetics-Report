package com.logan.diabetics.controller;


import com.logan.diabetics.model.AppUser;
import com.logan.diabetics.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("users")
public class UserController {

    @Autowired
    UserService userService;

    @PostMapping("add")
    public ResponseEntity<Boolean> addUser(@RequestBody AppUser newUser){

        return userService.addUser(newUser);
    }

    @PostMapping("login")
    public ResponseEntity<Boolean> login(@RequestBody AppUser curUser){
        return userService.login(curUser);
    }

}
