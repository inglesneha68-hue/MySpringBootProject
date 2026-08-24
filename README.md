As part of the requirement gathering for the digitization/automation of RC-6 (Annexure 5) – List of Branches Covered under Quarterly Review, we have reviewed the provided guidelines and format.
To proceed with the development and correctly define the input, data sources, field mapping, validations and user flow, we require clarification on the following points:
1. Source of Branch Details and Financial Data
In RC-6, the following details are required for each branch:
Branch Code
Branch Name
Advances as on 30.06.2026
Outstanding Food Credit included in Advances
NPA level included in Advances
Please confirm:
Will Branch Code and Branch Name be fetched automatically from any existing Bank system/database, or will the end user enter/upload them?
From which system/report/source will the Advances and NPA figures be obtained?
Will the above financial figures be provided through an existing system/API, database, Excel/CSV upload, or manual entry?
If the data is available through an existing report/system, please provide the report name/source and sample data so that field-level mapping can be defined.
Are all these fields expected to be user-input fields, or should the application fetch/populate them automatically?
2. Food Credit and SAMB/SAR Exclusion
As per the guidelines, while calculating the 50% coverage of advances, outstanding food credit and advances of SAMB/SAR branches are to be excluded.
Please clarify:
How can the system identify whether an advance belongs to Food Credit or SAMB/SAR?
Is there any existing field/code/master available for this identification?
Should the system automatically calculate the eligible advances after these exclusions?
3. NPA Data
The guidelines state that the review should cover at least 50% of NPAs at whole-bank level.
Please confirm the source of the NPA amount and the field/system from which it should be fetched.
Also, should the application calculate the NPA coverage percentage automatically based on the total NPA and selected branches?
4. Annexure-2A / RC-2
The guidelines mention that:
The total advances and total NPAs reported in RC-6 (Annexure 5) should tally with the figures reported in RC-2 (Annexure 2A).
Could you please provide the RC-2 (Annexure 2A) format/sample and clarify its source?
We need this to understand:
Which figures from RC-2 should be used for validation/tallying.
How the Total Advances and Total NPAs in RC-6 should be mapped against RC-2.
Whether RC-2 data will also be available from a system/report or will be uploaded manually.
5. Branch Review Status / Coverage Details
The guidelines indicate that branches may be covered/reviewed by different parties such as SCAs, Concurrent Auditors, Branch Managers, etc.
Please confirm the required fields for capturing the review status and reviewer details for each branch and whether these details will be entered manually or sourced from another system.
6. End User / Banker Details
Please confirm which department/business unit and role will be the primary end user of this application.
Also, please clarify whether different user roles are required, for example:
Branch/Branch Manager
Circle/Business Unit
Auditor/SCA
CMC/Reviewing Authority
Corporate Centre/FR&T Department
This will help us define the appropriate user access and workflow.
7. Sample Data / Existing Reports
To proceed with the field mapping and development, kindly provide:
Sample RC-6 data with at least a few branch records.
RC-2 (Annexure 2A) sample/format.
Sample source report/system extract containing Branch Code, Branch Name, Advances, Food Credit and NPA data.
Any existing mapping/master for Branch Code, branch type and SAMB/SAR classification, if applicable.
These clarifications will help us finalize the data flow, field mapping, validations and application architecture before development.
Regards,
[Your Name]
[Team/Department]Dear Sir/Madam,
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
