package com.booking.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ViewerLoginRequestDTO {

    @NotBlank
    private String username;
    @NotBlank
    private String password;
}
