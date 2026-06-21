package com.example.demo.audit;

public interface AuditService {

    void log(String action,
             String details);
}