package com.booking.dto;

import com.booking.constants.Role;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ViewerResponseDTO {

    private long userId;

    private String username;

    private String email;

    private Role role;
}
