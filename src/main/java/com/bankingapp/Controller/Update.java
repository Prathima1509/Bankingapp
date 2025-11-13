package com.bankingapp.Controller;

import java.io.IOException;

import com.bankingapp.Model.Model;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/Update")
public class Update extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String name = req.getParameter("uname");
		int balance = Integer.parseInt(req.getParameter("bal"));
		Model m=new Model();
		m.setUname(name);
		m.setBalance(balance);
		boolean b=m.updateUser();
		if(b==true) {
			resp.sendRedirect("/BankingApp/UpdateSuccess.html");
		}
		else {
			resp.sendRedirect("/BankingApp/UpdateFail.html");
		}
	}
}
