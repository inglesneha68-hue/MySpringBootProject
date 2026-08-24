#Dear Sir/Madam,
As part of requirement gathering for the automation of RC-6 (Annexure 5), we need a few clarifications regarding data sources and field mapping:
Input/Data Source:
Will Branch Code & Branch Name be fetched from an existing system/master?
From which system/report will the Advances as on 30.06.2026, Food Credit and NPA figures be sourced?
Will these fields be system-generated, uploaded through Excel, or entered manually?
Food Credit & SAMB/SAR:
How will Food Credit and SAMB/SAR advances be identified for exclusion from the 50% calculation?
RC-2 (Annexure 2A):
Please provide the RC-2 (Annexure 2A) format/sample, as RC-6 total Advances and NPAs need to be tallied with RC-2.
End User:
Please confirm the department and role of the end user/banker who will use this application.
Sample Data:
Please provide a sample RC-6/source report to help us finalize the field mapping and data flow.
Regards,
[Your Name]




MySpringBootProject
A simple API creation with springboot




echo %SPRING_DATASOURCE_DRIVER_CLASS_NAME%
echo %SPRING_DATASOURCE_URL%
echo %SPRING_DATASOURCE_USERNAME%


package com.fincore.TemplateConfigurationService.exception;

import jakarta.validation.ValidationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(TemplateNotFoundException.class)
    public ResponseEntity<?> handleTemplateNotFound(TemplateNotFoundException ex) {

        log.error("Template not found", ex);

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(error("NOT_FOUND", "Requested template was not found."));
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<?> handleBadRequest(BadRequestException ex) {

        log.warn("Bad request", ex);

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(error("BAD_REQUEST", "Invalid request."));
    }

    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<?> handleValidationException(ValidationException ex) {

        log.warn("Validation failed", ex);

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(error("VALIDATION_ERROR", "Validation failed."));
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<?> handleAccessDenied(AccessDeniedException ex) {

        log.warn("Access denied", ex);

        return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(error("FORBIDDEN", "Access denied."));
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<?> handleConflict(DataIntegrityViolationException ex) {

        log.error("Database conflict", ex);

        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(error("CONFLICT", "Request could not be completed."));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<?> handleIllegalArgument(IllegalArgumentException ex) {

        log.warn("Illegal argument", ex);

        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(error("BAD_REQUEST", "Invalid request."));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleValidation(MethodArgumentNotValidException ex) {

        Map<String, String> fieldErrors = new HashMap<>();

        for (FieldError fieldError : ex.getBindingResult().getFieldErrors()) {
            fieldErrors.put(fieldError.getField(), fieldError.getDefaultMessage());
        }

        Map<String, Object> body = new HashMap<>();
        body.put("code", "VALIDATION_ERROR");
        body.put("message", "Validation failed.");
        body.put("errors", fieldErrors);

        return ResponseEntity.badRequest().body(body);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handleException(Exception ex) {

        log.error("Unexpected error", ex);

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(error("INTERNAL_SERVER_ERROR", "Unexpected error occurred."));
    }

    private Map<String, Object> error(String code, String message) {

        Map<String, Object> response = new HashMap<>();
        response.put("code", code);
        response.put("message", message);

        return response;
    }
}
