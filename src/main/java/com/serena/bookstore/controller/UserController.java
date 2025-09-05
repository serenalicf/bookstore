package com.serena.bookstore.controller;

import com.serena.bookstore.core.BaseResult;
import com.serena.bookstore.persistence.entity.User;
import com.serena.bookstore.service.jpa.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserController {
    private static final String DEFAULT_ROLE = "ROLE_USER";

    @Autowired
    private UserService userService;

    @PostMapping
    public ResponseEntity<BaseResult> registerUser(@RequestBody User user) {
        user.setRoles(DEFAULT_ROLE);
        user.setPassword(new BCryptPasswordEncoder().encode(user.getPassword()));
        userService.register(user);
        BaseResult result = new BaseResult();
        result.setCode(HttpStatus.OK.value());
        result.setMsg("User registered successfully");
        return ResponseEntity.ok(result);
    }
}
