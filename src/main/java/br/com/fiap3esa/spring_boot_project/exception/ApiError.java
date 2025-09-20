package br.com.fiap3esa.spring_boot_project.exception;

import java.util.List;

public class ApiError {
    private String message;
    private List<String> details;

    public ApiError(String message, List<String> details) {
        this.message = message;
        this.details = details;
    }

    // Getters
    public String getMessage() {
        return message;
    }

    public List<String> getDetails() {
        return details;
    }
}