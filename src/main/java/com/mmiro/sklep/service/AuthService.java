package com.mmiro.sklep.service;

import com.mmiro.sklep.dto.UserDto;
import com.mmiro.sklep.request.LoginRequest;

public interface AuthService {
    void register(UserDto userDto);

    boolean login(LoginRequest loginRequest);
}
