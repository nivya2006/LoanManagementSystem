package com.loan.dao;

import java.util.List;
import com.loan.model.Loan;

public interface LoanDAO {

    boolean addLoan(Loan loan);
    List<Loan> getAllLoans();
    boolean updateLoan(Loan loan);
    boolean deleteLoan(int loanId);
}
