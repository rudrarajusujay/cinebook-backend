package com.booking.service;

import com.booking.dto.ViewerRequestDTO;
import com.booking.dto.ViewerResponseDTO;

public interface ViewerSignup {

    public ViewerResponseDTO signup(ViewerRequestDTO viewerRequestDTO);

}
