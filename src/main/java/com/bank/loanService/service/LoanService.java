package com.bank.loanService.service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.bank.loanService.dto.EmiResponse;
import com.bank.loanService.dto.LoanRequest;
import com.bank.loanService.dto.LoanResponse;
import com.bank.loanService.entity.Loan;
import com.bank.loanService.repository.LoanRepository;

@Service
public class LoanService {

    private final LoanRepository repository;

    public LoanService(LoanRepository repository) {
        this.repository = repository;
    }
    
    
    // THIS LOGIC ISSUE THE LOAN
    public LoanResponse issueLoan(LoanRequest request) {

        // Validate loan type
        if (request.getLoanType() == null) {
            throw new RuntimeException("Loan type must be specified");
        }

        String generatedLoanNumber = UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        double fixedInterestRate = determineInterestRate(request.getAmount(), request.getTermMonths());

        Loan loan = Loan.builder()
                .loanNumber(generatedLoanNumber)
                .amount(request.getAmount())
                .interestRate(fixedInterestRate)
                .termMonths(request.getTermMonths())
                .accountNumber(request.getAccountNumber())
                .issueDate(request.getIssueDate())
                .loanType(request.getLoanType()) // 👈 set loan type
                .status("ACTIVE")
                .build();

        return toResponse(repository.save(loan));
    }
    
    private LoanResponse toResponse(Loan loan) {
        return LoanResponse.builder()
                .loanNumber(loan.getLoanNumber())
                .amount(loan.getAmount())
                .interestRate(loan.getInterestRate())
                .termMonths(loan.getTermMonths())
                .issueDate(loan.getIssueDate())
                .accountNumber(loan.getAccountNumber())
                .status(loan.getStatus())
                .loanType(loan.getLoanType()) // 👈 include in response
                .build();
    }
    
    private double determineInterestRate(double amount, int months) {
        // Basic tiered logic
        if (amount <= 100000) return 8.5;
        else if (amount <= 500000) return 10.0;
        else return 12.0;
    }
    
 // End point to retrieve loan details by account number
    public List<LoanResponse> getAllLoansByAccount(String accountNumber) {
        List<Loan> loans = repository.findAllByAccountNumber(accountNumber);

        if (loans.isEmpty()) {
            throw new RuntimeException("No loans found for account number: " + accountNumber);
        }

        return loans.stream()
                    .map(this::toResponse)
                    .collect(Collectors.toList());
    }


    
    public LoanResponse getLoanByNumber(String accountNumber) {
        Loan loan = repository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Loan not found"));
        return toResponse(loan);
    }

 // End point to retrieve all issued loans
    public List<LoanResponse> getAllLoans() {
        return repository.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // End point to calculate EMI for a given loan number
    public List<EmiResponse> getAllEmisForAccount(String accountNumber) {
        List<Loan> loans = repository.findAllByAccountNumber(accountNumber);

        if (loans.isEmpty()) {
            throw new RuntimeException("No loans found for account number: " + accountNumber);
        }

        return loans.stream().map(loan -> {
            double P = loan.getAmount();
            double R = loan.getInterestRate() / 12 / 100;
            int N = loan.getTermMonths();
            double emi = (P * R * Math.pow(1 + R, N)) / (Math.pow(1 + R, N) - 1);
            emi = Math.round(emi * 100.0) / 100.0;

            return EmiResponse.builder()
                    .loanNumber(loan.getLoanNumber())
                    .amount(P)
                    .emiAmount(emi)
                    .termMonths(N)
                    .loanType(loan.getLoanType())
                    .build();
        }).collect(Collectors.toList());
    }
    
    //  // delete(status = closed)
    public void closeLoansByAccountNumber(String accountNumber) {
        List<Loan> loans = repository.findAllByAccountNumber(accountNumber);
        if (loans.isEmpty()) {
            throw new RuntimeException("No loans found for account number: " + accountNumber);
        }

        for (Loan loan : loans) {
            loan.setStatus("CLOSED");
        }

        repository.saveAll(loans);
    }

}
