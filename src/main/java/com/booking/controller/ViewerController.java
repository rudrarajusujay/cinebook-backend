package com.booking.controller;

import com.booking.dto.ViewerLoginRequestDTO;
import com.booking.dto.ViewerLoginResponseDTO;
import com.booking.dto.ViewerRequestDTO;
import com.booking.dto.ViewerResponseDTO;
import com.booking.service.ViewerLogin;
import com.booking.service.ViewerSignup;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cinebook")
@RequiredArgsConstructor
public class ViewerController {

    private final ViewerSignup viewerSignup;

    private final ViewerLogin viewerLogin;

    @PostMapping("/signup")
    @ResponseStatus(HttpStatus.CREATED)
    public ViewerResponseDTO signup(@Valid @RequestBody ViewerRequestDTO viewerRequestDTO){
        return viewerSignup.signup(viewerRequestDTO);
    }
    @PostMapping("/login")
    public ViewerLoginResponseDTO login(@Valid @RequestBody ViewerLoginRequestDTO viewerLoginRequestDTO){
        return viewerLogin.login(viewerLoginRequestDTO);
    }
    @GetMapping("/users")
    public String users(){
        return "Hello user!";
    }
}
