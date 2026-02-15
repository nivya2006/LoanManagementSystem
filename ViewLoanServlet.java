package com.loan.servlet;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.loan.dao.LoanDAO;
import com.loan.dao.LoanDAOImpl;

@WebServlet("/viewLoan")
public class ViewLoanServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        LoanDAO dao = new LoanDAOImpl();
        request.setAttribute("loanList", dao.getAllLoans());

        RequestDispatcher rd = request.getRequestDispatcher("view/view_loans.jsp");
        rd.forward(request, response);
    }
}
