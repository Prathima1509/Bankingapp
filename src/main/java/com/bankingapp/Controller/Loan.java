package com.bankingapp.Controller;

import java.io.IOException;

import com.bankingapp.Model.Model;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/Loan")
public class Loan extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String name = req.getParameter("uname");
        int accno = Integer.parseInt(req.getParameter("accno"));
        int age = Integer.parseInt(req.getParameter("age"));
        int loanAmount = Integer.parseInt(req.getParameter("loanAmount"));

        Model m = new Model();
        m.setUname(name);
        m.setAccno(accno);
        m.setAge(age);
        m.setLoanAmount(loanAmount);

        boolean result = m.applyLoan();

        if (result) {
            req.setAttribute("color", "limegreen");
            req.setAttribute("message", "Loan application successful!");
            req.setAttribute("details", "Dear " + name + ", your personal loan of ₹" + loanAmount + " has been approved.");
        } else {
            req.setAttribute("color", "red");
            req.setAttribute("message", "Loan application failed!");
            req.setAttribute("details", "Age limit must be between 21 and 60 years, or application could not be processed.");
        }
        req.getRequestDispatcher("LoanResult.jsp").forward(req, resp);
    }
}
