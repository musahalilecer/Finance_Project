package com.musahalilecer.authservice.controller;

import com.musahalilecer.authservice.dto.LoginResponseDto;
import com.musahalilecer.authservice.dto.LoginUserDto;
import com.musahalilecer.authservice.dto.RegisterUserDto;
import com.musahalilecer.authservice.model.User;
import com.musahalilecer.authservice.service.AuthenticationService;
import com.musahalilecer.authservice.service.JwtService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/auth")
@RestController
public class AuthenticationController {
    private final JwtService jwtService;
    private final AuthenticationService authenticationService;

    public AuthenticationController(JwtService jwtService, AuthenticationService authenticationService) {
        this.jwtService = jwtService;
        this.authenticationService = authenticationService;
    }

    @PostMapping("/signup")
    public ResponseEntity<User> register(@RequestBody RegisterUserDto registerUserDto) {
        User user = authenticationService.signUp(registerUserDto);
        return ResponseEntity.ok(user);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody LoginUserDto loginUserDto){
        User user = authenticationService.authenticate(loginUserDto);
        String token = jwtService.generateToken(user);
        LoginResponseDto loginResponseDto = new LoginResponseDto();
        loginResponseDto.setToken(token);
        loginResponseDto.setExpiresIn(jwtService.getExpirationTime());
        return ResponseEntity.ok(loginResponseDto);

        /*
        return ResponseEntity.ok()
                .header("Authorization", "Bearer " + token)
                .body(user);
         */
    }
}
