package com.igor.EcoPathAPI.authorization.controller;

import com.igor.EcoPathAPI.authorization.domain.dto.user.request.LoginUserRequestDTO;
import com.igor.EcoPathAPI.authorization.domain.dto.user.response.LoginUserResponseDTO;
import com.igor.EcoPathAPI.authorization.domain.dto.user.request.RegisterUserRequestDTO;
import com.igor.EcoPathAPI.authorization.services.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }


    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public void register(@RequestBody @Valid RegisterUserRequestDTO input) {
            userService.register(input);
        }

    @PostMapping("/login")
    @ResponseStatus(HttpStatus.OK)
    public LoginUserResponseDTO login(@RequestBody @Valid LoginUserRequestDTO input){
        return userService.login(input);
    }


}
