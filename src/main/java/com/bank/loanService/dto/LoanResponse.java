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
public class LoanResponse {
	
    private String loanNumber;
    private Double amount;
    private Double interestRate;
    private Integer termMonths;
    private LocalDate issueDate;
    private String accountNumber;
    private LoanType loanType;
    private String status;

}
