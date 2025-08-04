package com.bank.loanService.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bank.loanService.dto.EmiResponse;
import com.bank.loanService.dto.LoanRequest;
import com.bank.loanService.dto.LoanResponse;
import com.bank.loanService.service.LoanService;

@RestController // Marks this class as a REST controller that handles HTTP requests
@RequestMapping("/api/loans") // All end points in this controller will be prefixed with /api/loans
public class LoanController {

    // Dependency on the LoanService to perform business logic
    private LoanService service;

    // Constructor-based dependency injection for LoanService
    public LoanController(LoanService service) {
        this.service = service;
    }

    // End point to issue a new loan
    @PostMapping
    public ResponseEntity<LoanResponse> issueLoan(@RequestBody LoanRequest request) {
        // Calls the service to process the loan request and returns the response
        return ResponseEntity.ok(service.issueLoan(request));
    }
    
 // End point to retrieve all issued loans
    @GetMapping
    public ResponseEntity<List<LoanResponse>> getAllLoans() {
        // Calls the service to get the list of all loans
        return ResponseEntity.ok(service.getAllLoans());
    }

    // End point to retrieve loan details by account number
    @GetMapping("/{accountNumber}")
    public ResponseEntity<List<LoanResponse>> getAllLoansByAccount
    (@PathVariable("accountNumber") String accountNumber) {
        return ResponseEntity.ok(service.getAllLoansByAccount(accountNumber));
    }


    

    // End point to calculate EMI for a given loan number
    @GetMapping("/{accountNumber}/emis")
    public ResponseEntity<List<EmiResponse>> getAllEmisForAccount(@PathVariable("accountNumber") String accountNumber) {
        return ResponseEntity.ok(service.getAllEmisForAccount(accountNumber));
    }

    
    // delete(status = closed)
    @PutMapping("/close/{accountNumber}")
    public ResponseEntity<String> closeLoans(@PathVariable("accountNumber") String accountNumber) {
        service.closeLoansByAccountNumber(accountNumber);
        return ResponseEntity.ok("All loans for account number " + accountNumber + " have been marked as CLOSED.");
    }



}
