package com.booking.dto;

import com.booking.constants.Role;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ViewerLoginResponseDTO {

    private String username;

    private Role role;

    private String token;

    private String tokenType;

}
