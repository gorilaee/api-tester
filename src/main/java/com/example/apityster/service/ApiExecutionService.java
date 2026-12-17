package com.example.apityster.service;

import com.example.apityster.dto.ApiResponseDto;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.*;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestTemplate;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ApiExecutionService {

    private final ObjectMapper objectMapper = new ObjectMapper();

    public ApiResponseDto executeRequest(String url, String method, String headersJson, String bodyPayload, String clientCookie) {
        long startTime = System.currentTimeMillis();
        ApiResponseDto responseDto = new ApiResponseDto();

        try {
            // Configure RestTemplate with timeouts (10 seconds)
            SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
            factory.setConnectTimeout(10000);
            factory.setReadTimeout(10000);
            RestTemplate restTemplate = new RestTemplate(factory);

            // Parse headers
            HttpHeaders headers = new HttpHeaders();
            boolean hasCookieHeader = false;
            if (headersJson != null && !headersJson.trim().isEmpty()) {
                try {
                    Map<String, Object> headerMap = objectMapper.readValue(headersJson, Map.class);
                    for (Map.Entry<String, Object> entry : headerMap.entrySet()) {
                        if (entry.getValue() != null) {
                            headers.set(entry.getKey(), entry.getValue().toString());
                            if (entry.getKey().equalsIgnoreCase("Cookie")) {
                                hasCookieHeader = true;
                            }
                        }
                    }
                } catch (Exception e) {
                    // Fallback or ignore header parse error, set default content type if not present
                }
            }

            // If testing local endpoint and no cookie header specified, forward client session cookie
            if (!hasCookieHeader && clientCookie != null && !clientCookie.isEmpty()) {
                if (url.contains("localhost") || url.contains("127.0.0.1") || url.startsWith("/")) {
                    headers.set("Cookie", clientCookie);
                }
            }

            // Ensure Content-Type is application/json for methods with body if not set
            if (bodyPayload != null && !bodyPayload.trim().isEmpty() && !headers.containsKey(HttpHeaders.CONTENT_TYPE)) {
                headers.setContentType(MediaType.APPLICATION_JSON);
            }

            HttpMethod httpMethod = HttpMethod.valueOf(method.toUpperCase());

            HttpEntity<String> entity;
            if (httpMethod == HttpMethod.GET || httpMethod == HttpMethod.DELETE || (bodyPayload == null || bodyPayload.trim().isEmpty())) {
                entity = new HttpEntity<>(headers);
            } else {
                entity = new HttpEntity<>(bodyPayload, headers);
            }

            ResponseEntity<String> response = restTemplate.exchange(url, httpMethod, entity, String.class);
            long duration = System.currentTimeMillis() - startTime;

            responseDto.setStatusCode(response.getStatusCodeValue());
            responseDto.setStatusText(response.getStatusCode().name());
            responseDto.setDurationMs(duration);
            responseDto.setHeaders(response.getHeaders());

            String responseBody = response.getBody();
            responseDto.setBody(responseBody != null ? responseBody : "");
            responseDto.setJson(isJsonResponse(response.getHeaders(), responseBody));

        } catch (HttpStatusCodeException e) {
            long duration = System.currentTimeMillis() - startTime;
            responseDto.setStatusCode(e.getRawStatusCode());
            responseDto.setStatusText(e.getStatusText());
            responseDto.setDurationMs(duration);
            responseDto.setHeaders(e.getResponseHeaders() != null ? e.getResponseHeaders() : Collections.emptyMap());
            String responseBody = e.getResponseBodyAsString();
            responseDto.setBody(responseBody != null ? responseBody : e.getMessage());
            responseDto.setJson(isJsonResponse(e.getResponseHeaders(), responseBody));

        } catch (Exception e) {
            long duration = System.currentTimeMillis() - startTime;
            responseDto.setStatusCode(0);
            responseDto.setStatusText("ERROR");
            responseDto.setDurationMs(duration);
            responseDto.setHeaders(new HashMap<>());
            responseDto.setBody("Request Execution Failed: " + e.getMessage());
            responseDto.setJson(false);
        }

        return responseDto;
    }

    private boolean isJsonResponse(HttpHeaders headers, String body) {
        if (headers != null && headers.getContentType() != null) {
            MediaType contentType = headers.getContentType();
            if (contentType.includes(MediaType.APPLICATION_JSON) || contentType.getSubtype().contains("json")) {
                return true;
            }
        }
        if (body != null) {
            String trimmed = body.trim();
            return (trimmed.startsWith("{") && trimmed.endsWith("}")) || (trimmed.startsWith("[") && trimmed.endsWith("]"));
        }
        return false;
    }
}
