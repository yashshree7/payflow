package com.yashshree.payflow.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginResponseDTO {

    private String message;

    private String token;

    private String email;

    private String role;
}
