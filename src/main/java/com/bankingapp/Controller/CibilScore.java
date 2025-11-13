package com.bankingapp.Controller;

import java.io.IOException;
import java.util.Random;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/CibilScore")
public class CibilScore extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");

        HttpSession session = req.getSession(false);
        if (session == null) {
            resp.sendRedirect("SessionExpired.html");
            return;
        }

        String uname = (String) session.getAttribute("uname");
        Random random = new Random();
        int score = 630 + random.nextInt(131);
        req.setAttribute("uname", uname);
        req.setAttribute("score", score);
        req.getRequestDispatcher("CibilResult.jsp").forward(req, resp);
    }
}
