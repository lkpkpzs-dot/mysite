package org.lkp.lkp.module.auth.dto;

import lombok.Data;

/**
 * Login request for the single administrator account.
 */
@Data
public class LoginRequest {
    private String username;
    private String password;
}
