package com.bankingapp.Controller;

import java.io.IOException;

import com.bankingapp.Model.Model;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@WebServlet("/Login")
public class Login extends HttpServlet {
	private HttpSession session;

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String uname = req.getParameter("uname");
		String password = req.getParameter("pwd");
		session = req.getSession();
		Model m=new Model();
		m.setUname(uname);
		m.setPassword(password);
		boolean res=m.loginUser();
		if(res==true) {
			session.setAttribute("accno", m.getAccno());
			resp.sendRedirect("/BankingApp/LoginSuccess.html");
		}
		else {
			resp.sendRedirect("/BankingApp/LoginFail.html");
		}
	}
}
