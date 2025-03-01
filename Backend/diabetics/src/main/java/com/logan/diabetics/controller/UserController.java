package com.logan.diabetics.controller;


import com.logan.diabetics.model.AppUser;
import com.logan.diabetics.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("users")
@CrossOrigin(origins = "http://localhost:5173", allowedHeaders = "*", allowCredentials = "true")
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

    @GetMapping("summary/{username}")
    public ResponseEntity<String> getSummary(@PathVariable String username){
        AppUser user = new AppUser();
        user.setUsername(username);
        String summary = userService.generateSummary(user);
        return ResponseEntity.ok(summary);
    }

}
