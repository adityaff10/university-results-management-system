package com.UniversityResults;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class ResultController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	StudentDAO ref;

	public void init() {
		try {
			ref = new StudentDAO();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	protected void service(HttpServletRequest request, HttpServletResponse response) {
		try {
			int id = Integer.parseInt(request.getParameter("uid"));
//			ref.getStudent(id);
			Student student = ref.getStudent(id);
			HttpSession session = request.getSession(true); // for first time we are creating object
			if (student != null) {
				int m1 = student.getMarks1();
				int m2 = student.getMarks2();
				int m3 = student.getMarks3();
//				HttpSession session = request.getSession(true); // for first time we are creating object
				session.setAttribute("marks1", m1);
				session.setAttribute("marks2", m2);
				session.setAttribute("marks3", m3);
				request.getRequestDispatcher("PercentageController").forward(request, response);
			} else {
				 // ID not found, redirect to a friendly page or back to input form
				response.sendRedirect("viewResult.html");
			}		
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}