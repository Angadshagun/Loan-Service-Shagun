package com.bank.loanService.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bank.loanService.entity.Loan;

public interface LoanRepository extends JpaRepository<Loan, String> {
    Optional<Loan> findByAccountNumber(String accountNumber);
    List<Loan> findAllByAccountNumber(String accountNumber);
    void deleteByAccountNumber(String accountNumber);
    boolean existsByAccountNumber(String accountNumber);

}
