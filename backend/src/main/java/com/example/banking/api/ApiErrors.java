package com.example.banking.api;
import com.example.banking.model.Models.ErrorBody;
import com.example.banking.service.ApiFailure;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestControllerAdvice
public class ApiErrors {
    @ExceptionHandler(ApiFailure.class) public ResponseEntity<ErrorBody> failure(ApiFailure e,HttpServletRequest req){return ResponseEntity.status(e.status).body(new ErrorBody(e.code,(String)req.getAttribute("correlationId")));}
}
