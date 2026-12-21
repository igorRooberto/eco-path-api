package com.igor.EcoPathAPI.authorization.services;

import com.igor.EcoPathAPI.authorization.domain.dto.user.request.LoginUserRequestDTO;
import com.igor.EcoPathAPI.authorization.domain.dto.user.response.LoginUserResponseDTO;
import com.igor.EcoPathAPI.authorization.domain.dto.user.request.RegisterUserRequestDTO;
import com.igor.EcoPathAPI.authorization.domain.entities.User;
import com.igor.EcoPathAPI.shared.exception.custom.BadRequestException;
import com.igor.EcoPathAPI.shared.exception.custom.ConflictException;
import com.igor.EcoPathAPI.authorization.repositories.UserRepository;
import com.igor.EcoPathAPI.authorization.infrastructure.security.TokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;

    public void register(RegisterUserRequestDTO input){

        if(userRepository.existsByUserName(input.userName())){
            throw new ConflictException("Usuário já cadastrado com esse nome de usuário.");
        }

        String encryptedPassword = passwordEncoder.encode(input.password());

        User newUser = User.builder()
                .userName(input.userName())
                .password(encryptedPassword)
                .active(true)
                .build();

        userRepository.save(newUser);
    }

    public LoginUserResponseDTO login(LoginUserRequestDTO input){
        User user = userRepository.findByUserName(input.userName())
                .orElseThrow(() ->  new BadRequestException("Usuário ou senha inválidos."));

        if(!passwordEncoder.matches(input.password(), user.getPassword())){
            throw new BadRequestException("Usuário ou senha inválidos.");
        }

        String token = tokenService.generateToken(user);

        return new LoginUserResponseDTO(token);
    }

}
