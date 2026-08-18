package vallegrende.edu.pe.backend.dto;

import lombok.Data;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Data
public class LoginRequest {
    @NotBlank(message = "Email is required")
    @Email(message = "Format must be valid email")
    private String email;

    @NotBlank(message = "Password is required")
    private String password;
}
