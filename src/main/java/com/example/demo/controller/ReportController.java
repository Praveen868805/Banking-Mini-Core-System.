package com.example.demo.controller;

import com.example.demo.dto.response.StatementResponse;
import com.example.demo.service.ReportService;
import com.example.demo.util.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class ReportController {

    private final ReportService reportService;

    @GetMapping("/statement/{accountId}")
    public ResponseEntity<ApiResponse<List<StatementResponse>>> getStatement(
            @PathVariable Long accountId) {

        List<StatementResponse> statements =
                reportService.getStatement(accountId);

        ApiResponse<List<StatementResponse>> response =
                ApiResponse.<List<StatementResponse>>builder()
                        .success(true)
                        .message("Statement fetched successfully")
                        .data(statements)
                        .build();

        return ResponseEntity.ok(response);
    }
}