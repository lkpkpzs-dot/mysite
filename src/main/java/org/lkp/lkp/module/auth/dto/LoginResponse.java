package org.lkp.lkp.module.auth.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Login response containing the authenticated administrator name.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponse {
    private String username;
}
