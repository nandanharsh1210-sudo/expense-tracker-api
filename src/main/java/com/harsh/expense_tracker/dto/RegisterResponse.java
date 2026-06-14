package com.harsh.expense_tracker.dto;

import com.harsh.expense_tracker.entity.Role;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterResponse {

    private Long id;

    private String name;

    private String email;

    private Role role;
}