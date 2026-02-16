package com.dev.service.impl;

import com.dev.DTO.Request.LoginRequestDTO;
import com.dev.DTO.Request.RegisterRequestDTO;
import com.dev.model.User;
import com.dev.repository.UserRepo;
import com.dev.service.UserService;
import com.dev.util.JwtUtil;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class UserServiceImpl implements UserService
{

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @Override
    public void register(RegisterRequestDTO registerRequestDTO)
    {
        if (userRepo.findByEmail(registerRequestDTO.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists");
        }
        User user = new User();
        user.setEmail(registerRequestDTO.getEmail());
        user.setPassword(passwordEncoder.encode(registerRequestDTO.getPassword()));
        user.setRole("USER");
        userRepo.save(user);

    }

    @Override
    public String login(LoginRequestDTO loginRequestDTO)
    {
        User user = userRepo.findByEmail(loginRequestDTO.getEmail()).orElseThrow(()-> new RuntimeException("Invalid credentials"));

        if(!passwordEncoder.matches(loginRequestDTO.getPassword(),user.getPassword()))
        {
            throw new RuntimeException("Invalid credentials");
        }
        return jwtUtil.generateToken(user.getId().toString(),user.getRole());
    }
}
