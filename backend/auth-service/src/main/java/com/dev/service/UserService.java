package com.dev.service;

import com.dev.DTO.Request.LoginRequestDTO;
import com.dev.DTO.Request.RegisterRequestDTO;

public interface UserService
{
    void register(RegisterRequestDTO registerRequestDTO);
    String login(LoginRequestDTO loginRequestDTO);
}
