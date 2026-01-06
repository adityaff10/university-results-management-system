package com.UniversityResults;

import java.io.PrintWriter;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class PercentageController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public void service(HttpServletRequest request, HttpServletResponse response) {
		try {
			response.setContentType("text/html");
			
			PrintWriter pw = response.getWriter();
			HttpSession session = request.getSession();

			pw.println("<!DOCTYPE html>");
			pw.println("<html lang='en'>");
			pw.println("<head>");
			pw.println("<meta charset='UTF-8'>");
			pw.println("<title>Result</title>");
			pw.println("<style>");
			pw.println("body { font-family: 'Segoe UI', Tahoma, sans-serif; background: linear-gradient(135deg, #4b6cb7, #182848); display: flex; justify-content: center; align-items: center; min-height: 100vh; color: #fff; }");
			pw.println(".card { background: #fff; color: #182848; padding: 40px 30px; border-radius: 12px; box-shadow: 0 6px 20px rgba(0,0,0,0.2); width: 350px; text-align: center; }");
			pw.println("h1 { margin-bottom: 10px; }");
			pw.println("h2 { margin-bottom: 20px; color: #4b6cb7; }");
			pw.println("a { display: inline-block; margin-top: 20px; color: #fff; text-decoration: none; background: #4b6cb7; padding: 10px 20px; border-radius: 6px; transition: 0.3s; }");
			pw.println("a:hover { background: #182848; }");
			pw.println("</style>");
			pw.println("</head>");
			pw.println("<body>");
			pw.println("<div class='card'>");

			if (session != null && session.getAttribute("marks1") != null) {
				int m1 = (int) session.getAttribute("marks1");
				int m2 = (int) session.getAttribute("marks2");
				int m3 = (int) session.getAttribute("marks3");

				float percentage = ((float) (m1 + m2 + m3) / 300) * 100;
				pw.println("<h1>Your Result</h1>");
				pw.println("<h2>Percentage: " + String.format("%.2f", percentage) + "%</h2>");

				if (percentage >= 35) {
					pw.println("<p>Congratulations! You passed.</p>");
				} else {
					pw.println("<p>Unfortunately, you did not pass. Keep trying!</p>");
				}

				pw.println("<a href='http://localhost:9090/UniversityResultsProject/viewResult.html'>Check Another Result</a>");
			} else {
				pw.println("<h1>No Marks Found</h1>");
				pw.println("<p>Please enter a valid Student ID.</p>");
				pw.println("<a href='http://localhost:9090/UniversityResultsProject/viewResult.html'>Go Back</a>");
			}

			pw.println("</div>");
			pw.println("</body>");
			pw.println("</html>");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
}