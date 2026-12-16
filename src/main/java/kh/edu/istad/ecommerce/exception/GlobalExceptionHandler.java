package kh.edu.istad.ecommerce.exception;

import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ApiErrorResponse<?>> handle(ResponseStatusException exception) {
       ApiErrorResponse<?> body = ApiErrorResponse.builder()
               .code(exception.getStatusCode().toString())
               .message(exception.getReason())
               .build();
       return ResponseEntity.status(exception.getStatusCode()).body(body);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handle(MethodArgumentNotValidException e) {

        List<Map<String, Object>> errorList = new ArrayList<>();

        Consumer<? super FieldError> FieldError;
        e.getFieldErrors().forEach(fieldError -> {

            Map<String, Object> errorObj = new HashMap<>();

            errorObj.put("field", fieldError.getField());
            errorObj.put("reason", fieldError.getDefaultMessage());

            errorList.add(errorObj);
        });

        ProblemDetail pd = ProblemDetail.forStatusAndDetail(
                e.getStatusCode(),
                "Validation failed"
        );

        pd.setProperty("errors", errorList);

        return pd;
    }

}