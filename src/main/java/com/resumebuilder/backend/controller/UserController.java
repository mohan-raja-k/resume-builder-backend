package com.resumebuilder.backend.controller;

import com.resumebuilder.backend.model.UserModel; // or UserModel, if renamed
import com.resumebuilder.backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping({"/api/users"})
public class UserController {
    @Autowired
    UserService us;

    @PostMapping({"/register"})
    public UserModel register(@RequestBody UserModel um) {
        return us.registerUser(um);
    }
    @GetMapping({"/findByMail"})
    public UserModel findByEmail(@RequestParam String email)
    {
        return us.findByEmail(email);
    }
    @PostMapping({"/login"})
    public String login(@RequestParam String email, @RequestParam String password) {
        String token = us.login(email, password);
        if (token == null) {
            return "Invalid email or password";
        }
        return token;
    }
}