package com.loan.servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.loan.dao.LoanDAO;
import com.loan.dao.LoanDAOImpl;
import com.loan.model.Loan;

@WebServlet("/addLoan")
public class AddLoanServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            String name = request.getParameter("borrowerName");
            double amount = Double.parseDouble(request.getParameter("loanAmount"));
            float rate = Float.parseFloat(request.getParameter("interestRate"));
            String status = request.getParameter("status");

            Loan loan = new Loan(name, amount, rate, status);
            LoanDAO dao = new LoanDAOImpl();
            dao.addLoan(loan);

            response.sendRedirect("viewLoan");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
