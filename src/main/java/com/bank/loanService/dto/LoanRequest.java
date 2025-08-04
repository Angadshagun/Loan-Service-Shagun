package com.bank.loanService.dto;

import java.time.LocalDate;

import com.bank.loanService.LoanType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoanRequest {
    private String accountNumber;
    private Double amount;
    private Integer termMonths;
    private LocalDate issueDate;
    private LoanType loanType;
}
