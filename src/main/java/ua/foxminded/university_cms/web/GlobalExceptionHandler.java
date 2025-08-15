package ua.foxminded.university_cms.web;

import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.ui.Model;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import ua.foxminded.university_cms.service.exception.ResourceNotFoundException;

import java.util.List;

@ControllerAdvice
public class GlobalExceptionHandler {

    private static final String ERROR = "error";
    private static final String ERROR_DETAILS = "errorDetails";
    private static final String ERROR_CODE = "errorCode";

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(ResourceNotFoundException.class)
    public String handleNotFound(ResourceNotFoundException e, Model model, HttpServletRequest request) {
        logger.info("Resource not found at {}: {}", request.getRequestURL(), e.getMessage());
        model.addAttribute(ERROR, "Resource not found");
        model.addAttribute(ERROR_DETAILS, e.getMessage());
        model.addAttribute(ERROR_CODE, "404");
        return ERROR;
    }

    @ExceptionHandler(AccessDeniedException.class)
    public String handleAccessDenied(AccessDeniedException e, Model model, HttpServletRequest request) {
        logger.warn("Access denied for {}: {}", request.getRequestURL(), e.getMessage());
        model.addAttribute(ERROR, "Access Denied");
        model.addAttribute(ERROR_DETAILS, "You don't have permission to access this resource");
        model.addAttribute(ERROR_CODE, "403");
        return ERROR;
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public String handleDataIntegrityViolation(DataIntegrityViolationException e, Model model, HttpServletRequest request) {
        logger.error("Data integrity violation at {}: {}", request.getRequestURL(), e.getMessage());
        model.addAttribute(ERROR, "Data Validation Error");
        model.addAttribute(ERROR_DETAILS, "The operation couldn't be completed due to data constraints");
        model.addAttribute(ERROR_CODE, "400");
        return ERROR;
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public String handleValidationErrors(MethodArgumentNotValidException e, Model model, HttpServletRequest request) {
        logger.info("Validation errors at {}: {}", request.getRequestURL(), e.getMessage());

        List<String> errors = e.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage()).toList();

        model.addAttribute(ERROR, "Validation Failed");
        model.addAttribute(ERROR_DETAILS, "Please correct the following errors: " + String.join(", ", errors));
        model.addAttribute(ERROR_CODE, "400");
        return ERROR;
    }

    @ExceptionHandler(Exception.class)
    public String handleGenericException(Exception e, Model model, HttpServletRequest request) {
        logger.error("Unhandled exception at {}: ", request.getRequestURL(), e);
        model.addAttribute(ERROR, "An unexpected error occurred");
        model.addAttribute(ERROR_DETAILS, "Please try again later or contact support if the problem persists");
        model.addAttribute(ERROR_CODE, "500");
        return ERROR;
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public String handleMethodNotSupported(HttpRequestMethodNotSupportedException e, Model model, HttpServletRequest request) {
        logger.info("Method not supported at {}: {}", request.getRequestURL(), e.getMessage());
        model.addAttribute(ERROR, "Method Not Allowed");
        model.addAttribute(ERROR_DETAILS, "The requested HTTP method is not supported for this endpoint");
        model.addAttribute(ERROR_CODE, "405");
        return ERROR;
    }
}