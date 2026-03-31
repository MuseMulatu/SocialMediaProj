package et.edu.aau.socialmediaproj.controller;

import et.edu.aau.socialmediaproj.dto.UserRegistrationDTO;
import et.edu.aau.socialmediaproj.dto.UserResponseDTO;
import et.edu.aau.socialmediaproj.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponseDTO> register(@Valid @RequestBody UserRegistrationDTO dto) {

        return ResponseEntity.status(HttpStatus.CREATED).body(userService.registerUser(dto));
    }
}