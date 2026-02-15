package com.loan.servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.loan.dao.LoanDAO;
import com.loan.dao.LoanDAOImpl;

@WebServlet("/deleteLoan")
public class DeleteLoanServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        LoanDAO dao = new LoanDAOImpl();
        dao.deleteLoan(id);

        response.sendRedirect("viewLoan");
    }
}
