package com.resumebuilder.backend.service;

import com.resumebuilder.backend.model.UserModel;
import com.resumebuilder.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import com.resumebuilder.backend.config.JwtUtil;

@Service
public class UserService {
    @Autowired
    UserRepository userRepository;
    BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    public UserModel registerUser(UserModel user)
    {
        String encryptedPassword=passwordEncoder.encode(user.getPassword());
        user.setPassword(encryptedPassword);
        return userRepository.save(user);
    }

    public UserModel findByEmail(String email)
    {
        return userRepository.findByEmail(email);
    }
    @Autowired
    JwtUtil jwtUtil;

    public String login(String email, String password) {
        UserModel user = userRepository.findByEmail(email);
        if (user == null) {
            return null;
        }
        if (passwordEncoder.matches(password, user.getPassword())) {
            return jwtUtil.getToken(email);
        }
        return null;
    }
}
