package com.bankingapp.Controller;

import java.io.IOException;
import com.bankingapp.Model.Model;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/Transaction")
public class Transfer extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        try {
            int fromAcc = Integer.parseInt(req.getParameter("fromAcc"));
            int toAcc = Integer.parseInt(req.getParameter("toAcc"));
            int amount = Integer.parseInt(req.getParameter("amount"));

            Model m = new Model();
            String message = m.transferAmount(fromAcc, toAcc, amount);
            String color = (message.contains("Successful")) ? "limegreen" : "red";

            req.setAttribute("message", message);
            req.setAttribute("color", color);

            req.getRequestDispatcher("TransferResult.jsp").forward(req, resp);
        } catch (Exception e) {
            req.setAttribute("message", "Invalid input or server error!");
            req.setAttribute("color", "red");
            req.getRequestDispatcher("TransferResult.jsp").forward(req, resp);
        }
    }
}
