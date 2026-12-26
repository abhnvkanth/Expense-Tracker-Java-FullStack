package com.abhinavkanth.Expence.Tracker.App.Controller;

import java.util.Map;

import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

@RestControllerAdvice(assignableTypes = ExpenseApiController.class)
public class ExpenseApiExceptionHandler {

    @ExceptionHandler({ HttpMessageNotReadableException.class, MethodArgumentTypeMismatchException.class })
    public ResponseEntity<ApiError> handleMalformedRequest(Exception exception) {
        return ResponseEntity.badRequest().body(new ApiError(
                "Invalid request data",
                Map.of("request", "Check the JSON fields, date format (yyyy-MM-dd), and expense ID.")));
    }

    @ExceptionHandler(InvalidExpenseRequestException.class)
    public ResponseEntity<ApiError> handleInvalidExpense(InvalidExpenseRequestException exception) {
        return ResponseEntity.badRequest().body(new ApiError("Invalid request data", exception.getDetails()));
    }

    @ExceptionHandler(DataAccessException.class)
    public ResponseEntity<ApiError> handleDatabaseError(DataAccessException exception) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ApiError("The request could not be completed", Map.of()));
    }

    public record ApiError(String error, Map<String, String> details) {
    }

}
