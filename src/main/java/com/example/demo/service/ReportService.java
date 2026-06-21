package com.example.demo.service;

import com.example.demo.dto.response.StatementResponse;
import java.util.List;

public interface ReportService {

    List<StatementResponse> getStatement(Long accountId);
}