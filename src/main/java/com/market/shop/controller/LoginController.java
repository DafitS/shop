package com.market.shop.controller;


import com.market.shop.model.dto.TokenResponseDto;
import com.market.shop.model.dto.login.LoginDto;
import com.market.shop.service.LoginService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController()
@RequestMapping("/api/v1/login")
@RequiredArgsConstructor
public class LoginController {

    private final LoginService loginService;


    @PostMapping
    public TokenResponseDto login(@RequestBody LoginDto loginDto) {

        String loginJwtToken = loginService.login(loginDto.email(), loginDto.password());

        return new TokenResponseDto(loginJwtToken);


    }
}
