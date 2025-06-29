package com.example.demo.backend.Dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data @NoArgsConstructor @AllArgsConstructor @ToString
public class UserDTO {
    private String username;
    private String password;
    private String email;
    private Long roleId; // Assuming role is represented by an ID
}
