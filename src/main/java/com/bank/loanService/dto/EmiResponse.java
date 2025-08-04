package com.bank.loanService.dto;

import com.bank.loanService.LoanType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class EmiResponse {
    private String loanNumber;
    private double amount;
    private double emiAmount;
    private int termMonths;
    private LoanType loanType;
}
