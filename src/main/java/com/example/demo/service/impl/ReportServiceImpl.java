package com.example.demo.service.impl;

import com.example.demo.dto.response.StatementResponse;
import com.example.demo.entity.Transaction;
import com.example.demo.mapper.BankingMapper;
import com.example.demo.repository.TransactionRepository;
import com.example.demo.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReportServiceImpl implements ReportService {

    private final TransactionRepository transactionRepository;

    @Override
    public List<StatementResponse> getStatement(Long accountId) {

        List<Transaction> transactions =
                transactionRepository.findByAccountAccountId(accountId);

        List<StatementResponse> statementResponses =
                new ArrayList<>();

        for (Transaction transaction : transactions) {

            statementResponses.add(
                    BankingMapper.toStatementResponse(transaction)
            );
        }

        return statementResponses;
    }
}