package com.example.demo.audit;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.example.demo.entity.AuditLog;
import com.example.demo.repository.AuditLogRepository;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuditServiceImpl
        implements AuditService {

    private final AuditLogRepository
            auditLogRepository;

    @Override
    public void log(String action,
                    String details) {

        AuditLog log =
                AuditLog.builder()
                        .action(action)
                        .details(details)
                        .timestamp(
                                LocalDateTime.now())
                        .build();

        auditLogRepository.save(log);
    }
}