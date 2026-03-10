package com.jeeva.StudentProject.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Singular;

import java.util.Optional;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddStudentRequestDTO {
    @NotBlank(message = "First Name is required")
    @Size(min = 3, max = 30, message = "Name should be of length 3 to 30 characters")
    private String first_name;

    @NotBlank(message = "Last Name is required")
    private String last_name;

    @Email
    @NotBlank(message = "Email is required")
    private String email;

}
