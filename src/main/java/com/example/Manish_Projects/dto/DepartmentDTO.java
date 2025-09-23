package com.example.Manish_Projects.dto;

import com.example.Manish_Projects.annotations.CheckPasswordAnnotation;
import com.example.Manish_Projects.annotations.DateTimeAnnotation;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DepartmentDTO {
    private Long id;

    @NotNull(message = "Title Should not be null")
    private String title;

    @NotNull(message = "isActive is a required field.It should be either Active or Inactive")
    private boolean isActive;


//    @DateTimeAnnotation(pattern = "EEEE MMMM dd yyyy hh:mm:ss a", zone = "Asia/Kolkata",message = "Created At is Required")
    @CreationTimestamp
    private LocalDateTime createdAt;


//    @CheckPasswordAnnotation(message = "Password is required")
//    @Pattern(regexp = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{10,}$" ,message = "Password is required")
    @NotNull(message = "Password must not be null")
        private String password;

}
