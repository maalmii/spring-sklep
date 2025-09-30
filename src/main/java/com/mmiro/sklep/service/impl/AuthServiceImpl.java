package com.mmiro.sklep.service.impl;

import com.mmiro.sklep.request.LoginRequest;
import com.mmiro.sklep.dto.UserDto;
import com.mmiro.sklep.entity.User;
import com.mmiro.sklep.repos.UserRepository;
import com.mmiro.sklep.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class AuthServiceImpl implements AuthService {
    private final UserRepository userRepository;

    @Override
    public void register(UserDto userDto){
        User user = new User();
        user.setLogin(userDto.getLogin());
        user.setPassword(userDto.getPassword());
        userRepository.save(user);
    }

    @Override
    public boolean login(LoginRequest loginRequest) {
        return userRepository.findByLogin(loginRequest.getLogin())
                .map(user -> loginRequest.getPassword().equals(user.getPassword()))
                .orElse(false);
    }
}
