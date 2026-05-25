package com.claimsync.user.dto;

import com.claimsync.user.entity.Role;
import lombok.Data;
import java.util.UUID;

@Data
public class UserDto {
    private UUID id;
    private String email;
    private String fullName;
    private String phone;
    private Role role;
    private boolean active;
}
