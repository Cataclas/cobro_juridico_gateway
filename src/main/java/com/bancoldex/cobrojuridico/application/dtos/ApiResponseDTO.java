/*
 * Decompiled with CFR 0.152.
 */
package com.bancoldex.cobrojuridico.application.dtos;

public class ApiResponseDTO<T> {
    private boolean success;
    private T data;
    private String message;
    private String traceId;

    public ApiResponseDTO(boolean success, T data, String message) {
        this.success = success;
        this.data = data;
        this.message = message;
    }

    public ApiResponseDTO(boolean success, String message) {
        this.success = success;
        this.data = null;
        this.message = message;
    }

    public ApiResponseDTO(boolean success, String message, T data) {
        this.success = success;
        this.data = data;
        this.message = message;
    }

    public ApiResponseDTO(boolean success, String message, String traceId) {
        this.success = success;
        this.data = null;
        this.message = message;
        this.traceId = traceId;
    }

    public ApiResponseDTO(boolean success, String message, T data, String traceId) {
        this.success = success;
        this.data = data;
        this.message = message;
        this.traceId = traceId;
    }

    public static <T> ApiResponseDTO<T> success(T data, String message) {
        return new ApiResponseDTO<T>(true, data, message);
    }

    public boolean isSuccess() {
        return this.success;
    }

    public T getData() {
        return this.data;
    }

    public String getMessage() {
        return this.message;
    }

    public String getTraceId() {
        return this.traceId;
    }

    public void setTraceId(String traceId) {
        this.traceId = traceId;
    }
}

