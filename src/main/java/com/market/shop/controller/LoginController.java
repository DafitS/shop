package com.market.shop.controller;


import com.market.shop.model.dto.login.LoginDto;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController()
@RequestMapping("/api/v1/login")
public class LoginController {

    @PostMapping
    public void login(@RequestBody LoginDto loginDto) {


    }
}
