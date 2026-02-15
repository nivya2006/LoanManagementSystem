package com.loan.dao;

import java.sql.*;
import java.util.*;
import com.loan.model.Loan;
import com.loan.util.DBConnection;

public class LoanDAOImpl implements LoanDAO {

    Connection con = DBConnection.getConnection();

    public boolean addLoan(Loan loan) {
        try {
            String sql = "INSERT INTO loan (borrowername, loanamount, interestrate, status) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, loan.getBorrowerName());
            ps.setDouble(2, loan.getLoanAmount());
            ps.setFloat(3, loan.getInterestRate());
            ps.setString(4, loan.getStatus());

            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<Loan> getAllLoans() {
        List<Loan> list = new ArrayList<>();
        try {
            String sql = "SELECT * FROM loan";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Loan loan = new Loan(
                        rs.getInt("loanid"),
                        rs.getString("borrowername"),
                        rs.getDouble("loanamount"),
                        rs.getFloat("interestrate"),
                        rs.getString("status")
                );
                list.add(loan);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean updateLoan(Loan loan) {
        try {
            String sql = "UPDATE loan SET borrowername=?, loanamount=?, interestrate=?, status=? WHERE loanid=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, loan.getBorrowerName());
            ps.setDouble(2, loan.getLoanAmount());
            ps.setFloat(3, loan.getInterestRate());
            ps.setString(4, loan.getStatus());
            ps.setInt(5, loan.getLoanId());

            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean deleteLoan(int loanId) {
        try {
            String sql = "DELETE FROM loan WHERE loanid=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, loanId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
