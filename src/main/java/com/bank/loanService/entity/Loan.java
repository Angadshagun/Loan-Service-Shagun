package com.bank.loanService.entity;

import java.time.LocalDate;

import com.bank.loanService.LoanType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "loans")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Loan {

    @Id
    private String loanNumber;
    
    private String accountNumber;

    private Double amount;

    private Double interestRate;

    private Integer termMonths;

    private LocalDate issueDate;
    
    

    @Enumerated(EnumType.STRING)
    private LoanType loanType;

    @Column(nullable = false)
    private String status; // values: ACTIVE, CLOSED

}
