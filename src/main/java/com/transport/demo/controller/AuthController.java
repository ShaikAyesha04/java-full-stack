package com.transport.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.transport.demo.model.User;
import com.transport.demo.repository.UserRepository;
@RestController
@RequestMapping("/auth")
@CrossOrigin
public class AuthController {

    @Autowired
    private UserRepository userRepo;

    // ✅ LOGIN
    @PostMapping("/login")
    public User login(@RequestParam String email,
                      @RequestParam String password) {

        User user = userRepo.findByEmailAndPassword(email, password);

        if(user == null) {
            throw new RuntimeException("Invalid credentials");
        }

        return user;
    }

    // ✅ REGISTER (optional)
   @PostMapping("/register")
public User register(@RequestBody User user) {

    user.setRole("CUSTOMER"); // 🔥 force role

    return userRepo.save(user);
}
@PutMapping("/update-password")
public User updatePassword(@RequestParam String email,
                           @RequestParam String password) {

    User user = userRepo.findByEmail(email);

    if(user == null){
        throw new RuntimeException("User not found");
    }

    user.setPassword(password);

    return userRepo.save(user);
}
@PostMapping("/google-login")
public User googleLogin(@RequestBody User googleUser) {

    User user = userRepo.findByEmail(googleUser.getEmail());

    if(user == null){
        googleUser.setRole("CUSTOMER");
        return userRepo.save(googleUser);
    }

    return user;
}
@PutMapping("/update-profile")
public User updateProfile(@RequestBody User updatedUser) {

    User user = userRepo.findById(updatedUser.getId()).orElseThrow();

    user.setName(updatedUser.getName());
    user.setEmail(updatedUser.getEmail());
    // add more fields if needed (mobile etc.)
     user.setphone(updatedUser.getphone());

    return userRepo.save(user);
}
}