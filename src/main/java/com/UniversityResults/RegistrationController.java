package com.UniversityResults;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class RegistrationController extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
	StudentDAO ref;
	
	public void init() {
		try {
			ref = new StudentDAO();
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void service(HttpServletRequest req, HttpServletResponse res) {
		try {
			int id = Integer.parseInt(req.getParameter("uid"));
			String name = req.getParameter("un");
			String email = req.getParameter("ue");
			String phone = req.getParameter("uph");
			String password = req.getParameter("up");
			int marks1 = Integer.parseInt(req.getParameter("m1"));
			int marks2 = Integer.parseInt(req.getParameter("m2"));
			int marks3 = Integer.parseInt(req.getParameter("m3"));
			
//			boolean registered = ref.register(id, name, password, email, phone, marks1, marks2, marks3);
			
			// Create Student object
            Student student = new Student(id, name, marks1, marks2, marks3, email, phone, password);

            // Call DAO
            boolean registered = ref.registerStudent(student);
			
			if (registered) {
				res.sendRedirect("/UniversityResultsProject/login.html");
			} else {
				res.sendRedirect("/UniversityResultsProject/regFail.html");
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
	
}