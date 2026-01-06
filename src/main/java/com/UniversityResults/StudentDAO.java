package com.UniversityResults;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentDAO {
	
	private String jdbcURL = "jdbc:mysql://localhost:3306/feb";
	private String jdbcUsername = "your_username";
	private String jdbcPassword = "your_password";

	private static final String REGISTER_SQL = "INSERT INTO uniresults VALUES(?,?,?,?,?,?,?,?)";
	private static final String LOGIN_SQL = "SELECT * FROM uniresults WHERE id = ? AND password = ?";
	private static final String RESULT_SQL = "SELECT * FROM uniresults WHERE id = ?";
	
	// DB Connection
    protected Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); 
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        return DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
    }
    
    // Register Student
    public boolean registerStudent(Student student) {
        try (Connection con = getConnection(); 
             PreparedStatement ps = con.prepareStatement(REGISTER_SQL)) {

            ps.setInt(1, student.getId());
            ps.setString(2, student.getName());
            ps.setInt(3, student.getMarks1());
            ps.setInt(4, student.getMarks2());
            ps.setInt(5, student.getMarks3());
            ps.setString(6, student.getEmail());
            ps.setString(7, student.getPhone());
            ps.setString(8, student.getPassword());

            int rows = ps.executeUpdate();
            return rows > 0; // success if row inserted

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Login
    public boolean loginStudent(int id, String password) {
        try (Connection con = getConnection(); 
             PreparedStatement ps = con.prepareStatement(LOGIN_SQL)) {

            ps.setInt(1, id);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();
            return rs.next(); // true if user found

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Get Student by ID
    public Student getStudent(int id) {
        try (Connection con = getConnection(); 
             PreparedStatement ps = con.prepareStatement(RESULT_SQL)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Student(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("marks1"),
                    rs.getInt("marks2"),
                    rs.getInt("marks3"),
                    rs.getString("email"),
                    rs.getString("phone"),
                    rs.getString("password")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null; // not found
    }
    
}