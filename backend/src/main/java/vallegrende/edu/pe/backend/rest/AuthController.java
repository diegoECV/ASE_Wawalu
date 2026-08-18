package vallegrende.edu.pe.backend.rest;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import vallegrende.edu.pe.backend.dto.JwtResponse;
import vallegrende.edu.pe.backend.dto.LoginRequest;
import vallegrende.edu.pe.backend.model.User;
import vallegrende.edu.pe.backend.repository.UserRepository;
import vallegrende.edu.pe.backend.security.JwtUtils;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;

    @PostMapping("/login")
    public ResponseEntity<?> authenticateUser(@Valid @RequestBody LoginRequest loginRequest) {

        User user = userRepository.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new RuntimeException("Error: User not found."));

        if (!passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
            return ResponseEntity.badRequest().body("Error: Invalid password!");
        }

        if (!user.getIsActive()) {
            return ResponseEntity.badRequest().body("Error: User account is disabled!");
        }

        String jwt = jwtUtils.generateToken(user.getEmail());
        String role = user.getRole().getRoleName();

        return ResponseEntity.ok(new JwtResponse(
                jwt,
                user.getId(),
                user.getName(),
                user.getEmail(),
                role
        ));
    }
}
