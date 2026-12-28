package com.example.task.manager.service;

import com.example.task.manager.dto.LoginRequest;
import com.example.task.manager.dto.RegisterRequest;
import com.example.task.manager.entity.User;
import com.example.task.manager.repository.UserRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

public AuthService(
        UserRepository userRepository,
        PasswordEncoder passwordEncoder) {

    this.userRepository = userRepository;
    this.passwordEncoder = passwordEncoder;
}

    public User register(RegisterRequest request) {

        if (userRepository.existsByEmail(
                request.getEmail())) {

            throw new RuntimeException(
                    "Email already exists");
        }

        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(
    passwordEncoder.encode(
        request.getPassword()
    )
);
        user.setRole(request.getRole());

        return userRepository.save(user);
    }

    public User login(LoginRequest request) {

        User user =
                userRepository.findByEmail(
                        request.getEmail());

        if (user == null) {

            throw new RuntimeException(
                    "User not found");
        }
        System.out.println(
    "Entered Password = "
    + request.getPassword()
);

System.out.println(
    "Database Password = "
    + user.getPassword()
);

System.out.println(
    passwordEncoder.matches(
        request.getPassword(),
        user.getPassword()
    )
);
        if (!passwordEncoder.matches(
        request.getPassword(),
        user.getPassword())) {

    throw new RuntimeException(
            "Invalid Password");
}

        return user;
    }
}