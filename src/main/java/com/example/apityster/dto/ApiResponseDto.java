package com.example.apityster.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponseDto {
    private int statusCode;
    private String statusText;
    private long durationMs;
    private Map<String, List<String>> headers;
    private String body;
    private boolean json;
}
