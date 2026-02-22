package fr.gwizdo.springBootDemo.demo.controller;

import fr.gwizdo.springBootDemo.demo.dto.request.UserRegisterRequestDto;
import fr.gwizdo.springBootDemo.demo.dto.request.UserSignInRequestDto;
import fr.gwizdo.springBootDemo.demo.dto.response.ErrorResponseDto;
import fr.gwizdo.springBootDemo.demo.dto.response.SignInResponseDto;
import fr.gwizdo.springBootDemo.demo.dto.response.TestResponseDto;
import fr.gwizdo.springBootDemo.demo.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserService userService;

    public AuthController(
            UserService userService
    ) {
        this.userService = userService;
    }

    @GetMapping("/test")
    public ResponseEntity<?> test() {
        TestResponseDto responseBody = new TestResponseDto(
                "test OK",
                4537
        );
//        return new ResponseEntity<>(responseBody, HttpStatus.OK);
        return ResponseEntity.status(200).body(responseBody);
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody UserRegisterRequestDto userRegisterRequestDto) {
//        return ResponseEntity.status(501).body(new ErrorResponseDto("Not implemented yet"));
        this.userService.register(userRegisterRequestDto);
        Map<String, String> responseBody = new HashMap<>();
        responseBody.put("message", "User created successfully");
        return ResponseEntity.status(201).body(responseBody);
    }

    @PostMapping("/signin")
    public ResponseEntity<?> signIn(@Valid @RequestBody UserSignInRequestDto userSignInRequestDto) {
//        return ResponseEntity.status(501).body(new ErrorResponseDto("Not implemented yet"));
        return ResponseEntity.status(200).body(new SignInResponseDto(
                "Successful login",
                this.userService.signIn(userSignInRequestDto)
        ));
    }
}
