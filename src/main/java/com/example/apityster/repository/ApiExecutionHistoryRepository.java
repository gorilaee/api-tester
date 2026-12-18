package com.example.apityster.repository;

import com.example.apityster.model.ApiExecutionHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ApiExecutionHistoryRepository extends JpaRepository<ApiExecutionHistory, Long> {
    List<ApiExecutionHistory> findByUserIdOrderByExecutedAtDesc(Long userId);
    Optional<ApiExecutionHistory> findByIdAndUserId(Long id, Long userId);
    void deleteByUserId(Long userId);
}
