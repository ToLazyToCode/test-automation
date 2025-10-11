package com.SBA301.teauton.util;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse<T> {
    private String status;
    private String message;
    private T data;
    private Pagination pagination; // if there is pagination
    private ErrorDetail error; // if there is an error
    private LocalDateTime timestamp = LocalDateTime.now();

    public static <T> ApiResponse<T> success(T data, String message) {
        return ApiResponse.<T>builder()
                .status("success")
                .message(message)
                .data(data)
                .build();
    }

    public static <T> ApiResponse<T> success(String message) {
        return ApiResponse.<T>builder()
                .status("error")
                .message(message)
                .data(null)
                .build();
    }

    public static <T> ApiResponse<T> success(T data, String message, Pagination pagination) {
        return ApiResponse.<T>builder()
                .status("success")
                .message(message)
                .data(data)
                .pagination(pagination)
                .build();
    }

    public static <T> ApiResponse<T> error(String message) {
        return ApiResponse.<T>builder()
                .status("error")
                .message(message)
                .data(null)
                .build();
    }

    public static <T> ApiResponse<T> error(String message, String code, String details) {
        return ApiResponse.<T>builder()
                .status("error")
                .message(message)
                .error(ErrorDetail.builder()
                        .code(code)
                        .details(details)
                        .build()
                )
                .data(null)
                .build();
    }

    @Data
    @Builder
    public static class Pagination {
        private int page;
        private int size;
        private int totalPages;
        private long totalElements;
        private boolean lastPage;
        private boolean firstPage;
        private boolean hasNextPage;
        private boolean hasPreviousPage;
    }

    @Data
    @Builder
    public static class ErrorDetail {
        private String code;
        private String details;
    }
}
