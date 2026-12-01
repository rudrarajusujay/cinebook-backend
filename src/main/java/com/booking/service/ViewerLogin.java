package com.booking.service;

import com.booking.dto.ViewerLoginRequestDTO;
import com.booking.dto.ViewerLoginResponseDTO;

public interface ViewerLogin {

    public ViewerLoginResponseDTO login(ViewerLoginRequestDTO viewerLoginRequestDTO);
}
