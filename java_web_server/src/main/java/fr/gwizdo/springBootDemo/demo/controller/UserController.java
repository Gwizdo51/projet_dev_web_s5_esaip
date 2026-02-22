package fr.gwizdo.springBootDemo.demo.controller;

import fr.gwizdo.springBootDemo.demo.dto.response.UserResponseDto;
import fr.gwizdo.springBootDemo.demo.model.User;
import fr.gwizdo.springBootDemo.demo.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    public UserController(
            UserService userService
    ) {
        this.userService = userService;
    }

    @GetMapping("/me")
    public ResponseEntity<?> getAuthenticatedUser() {
        User currentUser = this.userService.getAuthenticatedUser();
        UserResponseDto responseDto = new UserResponseDto(
                currentUser.getName(),
                currentUser.getEmail(),
                currentUser.getImageUrl(),
                currentUser.getCreatedAt(),
                currentUser.getUpdatedAt(),
                currentUser.getDeletedAt()
        );
        return ResponseEntity.status(200).body(responseDto);
    }
}
