package com.UniversityResults;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class LoginController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	 private StudentDAO ref;

	public void init() {
		try {
			ref = new StudentDAO();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void service(HttpServletRequest req, HttpServletResponse res) {
		try {
			int id = Integer.parseInt(req.getParameter("uid"));
			String password = req.getParameter("up");
			boolean loggedIn = ref.loginStudent(id, password);

			if (loggedIn) {
				res.sendRedirect("/UniversityResultsProject/viewResult.html");
			} else {
				res.sendRedirect("/UniversityResultsProject/loginFail.html");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}