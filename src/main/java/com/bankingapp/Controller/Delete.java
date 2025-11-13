package com.bankingapp.Controller;

import java.io.IOException;

import com.bankingapp.Model.Model;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/Delete")
public class Delete extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int id = Integer.parseInt(req.getParameter("uid"));
		Model m=new Model();
		m.setUid(id);
		boolean b=m.deleteUser();
		if(b==true) {
			resp.sendRedirect("/BankingApp/DeleteSuccess.html");
		}
		else {
			resp.sendRedirect("/BankingApp/DeleteFail.html");
		}
	}
}
