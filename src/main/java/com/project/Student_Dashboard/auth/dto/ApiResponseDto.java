package com.project.Student_Dashboard.auth.dto;

public class ApiResponseDto {

    private String message;
    private boolean success;
    private Object data;

    public ApiResponseDto() {}

    public ApiResponseDto(String message, boolean success) {
        this.message = message;
        this.success = success;
    }

    public ApiResponseDto(String message, boolean success, Object data) {
        this.message = message;
        this.success = success;
        this.data = data;
    }

    public String getMessage() {
        return message;
    }

    public boolean isSuccess() {
        return success;
    }

    public Object getData() {
        return data;
    }
}
