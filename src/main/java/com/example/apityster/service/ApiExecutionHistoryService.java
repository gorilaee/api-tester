package com.example.apityster.service;

import com.example.apityster.dto.ApiResponseDto;
import com.example.apityster.model.ApiExecutionHistory;
import com.example.apityster.model.ApiProfile;
import com.example.apityster.model.User;
import com.example.apityster.repository.ApiExecutionHistoryRepository;
import com.example.apityster.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ApiExecutionHistoryService {

    @Autowired
    private ApiExecutionHistoryRepository historyRepository;

    @Autowired
    private UserRepository userRepository;

    public List<ApiExecutionHistory> getHistoryByUser(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found: " + username));
        return historyRepository.findByUserIdOrderByExecutedAtDesc(user.getId());
    }

    public ApiExecutionHistory getHistoryByIdAndUser(Long id, String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found: " + username));
        return historyRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new RuntimeException("History record not found or access denied"));
    }

    public void logExecution(String username, ApiProfile profile, String url, String method, String requestBody, ApiResponseDto result) {
        try {
            User user = userRepository.findByUsername(username).orElse(null);
            if (user == null) return;

            ApiExecutionHistory history = new ApiExecutionHistory();
            history.setUser(user);
            if (profile != null) {
                history.setProfileId(profile.getId());
                history.setProfileName(profile.getName());
            } else {
                history.setProfileName("Ad-hoc Request");
            }
            history.setUrl(url);
            history.setHttpMethod(method);
            history.setStatusCode(result.getStatusCode());
            history.setStatusText(result.getStatusText());
            history.setDurationMs(result.getDurationMs());
            history.setRequestBody(requestBody);
            history.setResponseBody(result.getBody());

            historyRepository.save(history);
        } catch (Exception e) {
            // Log error silently so execution doesn't fail due to history logging issues
            System.err.println("Failed to log execution history: " + e.getMessage());
        }
    }

    public void clearHistory(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found: " + username));
        historyRepository.deleteByUserId(user.getId());
    }
}
