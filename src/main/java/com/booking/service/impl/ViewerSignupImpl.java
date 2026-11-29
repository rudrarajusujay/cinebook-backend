package com.booking.service.impl;

import com.booking.constants.Role;
import com.booking.dao.ViewerRepository;
import com.booking.dto.ViewerRequestDTO;
import com.booking.dto.ViewerResponseDTO;
import com.booking.exception.DuplicateResourceException;
import com.booking.model.Viewer;
import com.booking.service.ViewerSignup;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ViewerSignupImpl implements ViewerSignup {
    private final ViewerRepository viewerRepository;

    private final PasswordEncoder passwordEncoder;

    @Override
    public ViewerResponseDTO signup(ViewerRequestDTO viewerRequestDTO) {

        if(viewerRepository.existsByUsername(viewerRequestDTO.getUsername())){
            throw new DuplicateResourceException("Username already taken");
        }
        if(viewerRepository.existsByEmail(viewerRequestDTO.getEmail())){
            throw new DuplicateResourceException("Email already registered");
        }
        Viewer viewer = new Viewer();
        viewer.setUsername(viewerRequestDTO.getUsername());
        viewer.setPassword(passwordEncoder.encode(viewerRequestDTO.getPassword()));
        viewer.setEmail(viewerRequestDTO.getEmail());
        viewer.setRole(Role.USER);

        Viewer savedViewer = viewerRepository.save(viewer);

        ViewerResponseDTO viewerResponseDTO = new ViewerResponseDTO();

        return ViewerResponseDTO.builder()
                .userId(savedViewer.getUserId())
                .username(savedViewer.getUsername())
                .email(savedViewer.getEmail())
                .role(savedViewer.getRole())
                .build();
    }
}
