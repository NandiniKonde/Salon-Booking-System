package com.servlet.register;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/register") 
public class RegisterServlet extends HttpServlet{
    //create the qurey
	
	private static final String INSERT_QUERY = "INSERT INTO APPOINMENTS(name, phoneNo, Email, Date, Time, Services, Messages) VALUES(?,?,?,?,?,?,?)";
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		// get printwriter
		PrintWriter pw=res.getWriter();
		// set content type
		res.setContentType("text/html");
		// read the form values
		String name = req.getParameter("name"); 
		String phone = req.getParameter("phone");
		String email = req.getParameter("email");
		String date = req.getParameter("date");
		String time = req.getParameter("time");
		String service = req.getParameter("service");
		String msg = req.getParameter("message");

		
		//load the jdbc driver
		
		try {
			Class.forName("com.mysql.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		// Create the connection
		
		try(Connection con = DriverManager.getConnection("jdbc:mysql:///salonbooking","root","@1234");
				PreparedStatement ps = con.prepareStatement(INSERT_QUERY);){
		   // set the values
			ps.setString(1, name);
			ps.setString(2, phone);
			ps.setString(3, email);
			ps.setString(4, date);
			ps.setString(5, time);
			ps.setString(6, service);
			ps.setString(7, msg);
			
			//Execute the query
			int count = ps.executeUpdate();
			
			if (count == 0) {
			    pw.println("Records Not Stored Into Database");
			} else {
				 res.sendRedirect("index.html"); // redirect to homepage
			}

		   }
		catch(SQLException se)
		{
		   pw.println(se.getMessage());
		   se.printStackTrace();
		   
		}
		catch(Exception e) {
			pw.println(e.getMessage());
			e.printStackTrace();
		}
		// close the stream
		pw.close();
	}
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		
		super.doPost(req, res);
	}
  
}