package com.dev.controller;

import com.dev.DTO.Request.LoginRequestDTO;
import com.dev.DTO.Request.RegisterRequestDTO;
import com.dev.service.UserService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@AllArgsConstructor
public class AuthController
{
    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequestDTO registerRequestDTO)
    {
        userService.register(registerRequestDTO);
        return ResponseEntity.ok("Registered");
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequestDTO loginRequestDTO , HttpServletResponse httpServletResponse)
    {
        String token = userService.login(loginRequestDTO);

        Cookie cookie = new Cookie("jwt",token);
        cookie.setHttpOnly(true);
        cookie.setSecure(false);
        cookie.setPath("/");
        cookie.setMaxAge(900);

        httpServletResponse.addCookie(cookie);
        return ResponseEntity.ok("Login Done");
    }

    @GetMapping("/test")
    public String test() {
        return "Working";
    }


}
