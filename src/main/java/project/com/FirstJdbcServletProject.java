package project.com;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/shiva")
public class FirstJdbcServletProject extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String url ="jdbc:postgresql://localhost:5432/employee_servlet_jdbc";
		String username="postgres";
		String pass ="root";
		try {
			Class.forName("org.postgresql.Driver");
			Connection con = DriverManager.getConnection(url,username,pass);
			Statement st =con.createStatement();
			String query ="CREATE TABLE EMPLOYEE(EMP_ID INT PRIMARY KEY ,EMP_NAME VARCHAR(20),EMP_EMAIL VARCHAR(50)) EMP_PASSWORD VARCHAR(20), EMP_SAL INT";
			System.out.println("table created");
		} 
		catch (ClassNotFoundException e) {
			e.printStackTrace();
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
}
