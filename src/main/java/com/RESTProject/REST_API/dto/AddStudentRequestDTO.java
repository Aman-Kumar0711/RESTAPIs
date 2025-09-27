package com.RESTProject.REST_API.dto;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
public class AddStudentRequestDTO {
    @NotBlank(message="Name should not be blank.")
    private String name;
    @Email
    @NotBlank(message="Email is required.")
    private String email;
}
