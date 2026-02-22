package fr.gwizdo.springBootDemo.demo.dto.request;

import fr.gwizdo.springBootDemo.demo.validator.EmailIsUnique;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.Length;

public record UserRegisterRequestDto(
        @NotBlank
        String name,

        @NotBlank
        @Email
        @EmailIsUnique
        String email,

        @NotBlank
        @Length(min = 5)
        String password
) {}
