package fr.gwizdo.springBootDemo.demo.component;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
//    public ResponseEntity<?> handleValidationErrors(MethodArgumentNotValidException e) {
    public ProblemDetail handleValidationErrors(MethodArgumentNotValidException e) {
        Map<String, String> errors = new HashMap<>();
        e.getBindingResult().getFieldErrors().forEach(fieldError -> {
            errors.put(
                    fieldError.getField(),
                    fieldError.getDefaultMessage()
            );
        });
//        return ResponseEntity.status(422).body(errors);
        ProblemDetail errorResponse = ProblemDetail.forStatusAndDetail(
                HttpStatus.valueOf(422),
                "Validation failed"
        );
        errorResponse.setProperty("fields", errors);
        return errorResponse;
    }

    @ExceptionHandler(Exception.class)
    public ProblemDetail handleDefaultException(Exception e) {
        ProblemDetail errorResponse = ProblemDetail.forStatusAndDetail(
                HttpStatus.valueOf(500),
                e.getMessage()
        );
        errorResponse.setProperty("description", "Unknown server error");
        return errorResponse;
    }
}
