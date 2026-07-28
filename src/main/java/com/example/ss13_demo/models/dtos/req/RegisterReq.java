package com.example.ss13_demo.models.dtos.req;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class RegisterReq {
    @NotBlank(message = "full name musst be not empty")
    private String fullname;
    @NotBlank(message = "user name musst be not empty")
    private String username;
    @NotBlank(message = "password musst be not empty")
    private String password;

}
