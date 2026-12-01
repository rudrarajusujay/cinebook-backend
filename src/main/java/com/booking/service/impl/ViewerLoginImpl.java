package com.booking.service.impl;

import com.booking.dao.ViewerRepository;
import com.booking.dto.ViewerLoginRequestDTO;
import com.booking.dto.ViewerLoginResponseDTO;
import com.booking.model.Viewer;
import com.booking.service.ViewerLogin;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ViewerLoginImpl implements ViewerLogin {

    private final PasswordEncoder passwordEncoder;

    private final ViewerRepository viewerRepository;

    private final AuthenticationManager authenticationManager;

    @Override
    public ViewerLoginResponseDTO login(ViewerLoginRequestDTO viewerLoginRequestDTO) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(viewerLoginRequestDTO.getUsername(), viewerLoginRequestDTO.getPassword()));

        Viewer viewer = viewerRepository.findByUsername(viewerLoginRequestDTO.getUsername())
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        return ViewerLoginResponseDTO.builder()
                .username(viewer.getUsername())
                .role(viewer.getRole())
                .build();
    }
}
