package com.demo;

import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class PtLogin extends HttpServlet
{
	public void doPost(HttpServletRequest req,HttpServletResponse res)
	{
		String email=req.getParameter("pEmail");
		
		String pass=req.getParameter("pass");
		
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con =  DriverManager.getConnection(
	                "jdbc:mysql://localhost:3306/doctors",
	                "root",
	                "Pass@123"
	        );
			
			
			PrintWriter pw=res.getWriter();
			
			PreparedStatement ps=con.prepareStatement("SELECT * FROM Patient_Reg WHERE p_email='"+email+"' AND pass='"+pass+"';");
			
			ResultSet rs=ps.executeQuery();
			if(rs.next())
			{
			
				 pw.println("<!DOCTYPE html>");
			        pw.println("<html>");
			        pw.println("<head>");
			        pw.println("<title>Patient Dashboard</title>");

			        // CSS
			        pw.println("<style>");

			        pw.println("* { margin: 0; padding: 0; box-sizing: border-box; font-family: Arial; }");

			        pw.println("body { background-color: #f4f6f9; }");

			        pw.println(".navbar {");
			        pw.println("background-color: #263544;");
			        pw.println("color: white;");
			        pw.println("padding: 20px 40px;");
			        pw.println("display: flex;");
			        pw.println("justify-content: space-between;");
			        pw.println("align-items: center;");
			        pw.println("}");

			        pw.println(".logout {");
			        pw.println("background-color: #e74c3c;");
			        pw.println("color: white;");
			        pw.println("padding: 10px 20px;");
			        pw.println("text-decoration: none;");
			        pw.println("border-radius: 5px;");
			        pw.println("}");

			        pw.println(".container { padding: 40px; }");

			        pw.println(".welcome { margin-bottom: 30px; }");

			        pw.println(".welcome h1 { color: #263544; margin-bottom: 10px; }");

			        pw.println(".cards { display: flex; gap: 20px; flex-wrap: wrap; }");

			        pw.println(".card {");
			        pw.println("background-color: white;");
			        pw.println("padding: 25px;");
			        pw.println("width: 250px;");
			        pw.println("border-radius: 10px;");
			        pw.println("box-shadow: 0 2px 10px rgba(0,0,0,0.1);");
			        pw.println("}");

			        pw.println(".card h3 { color: #263544; margin-bottom: 15px; }");

			        pw.println(".card p { color: #666; margin-bottom: 20px; }");

			        pw.println(".btn {");
			        pw.println("display: inline-block;");
			        pw.println("background-color: #007bff;");
			        pw.println("color: white;");
			        pw.println("padding: 10px 15px;");
			        pw.println("text-decoration: none;");
			        pw.println("border-radius: 5px;");
			        pw.println("}");

			        pw.println(".btn:hover { background-color: #0056b3; }");

			        pw.println("</style>");
			        pw.println("</head>");

			        // HTML Body
			        pw.println("<body>");

			        pw.println("<div class='navbar'>");
			        pw.println("<h2>Hospital Management System</h2>");
			        pw.println("<a href='patientLogout' class='logout'>Logout</a>");
			        pw.println("</div>");

			        pw.println("<div class='container'>");

			        pw.println("<div class='welcome'>");
			        pw.println("<h1>Welcome, "+rs.getString(2)+" !</h1>");
			        pw.println("<p>Manage your appointments and personal details.</p>");
			        pw.println("</div>");

			        pw.println("<div class='cards'>");

			        // Book Appointment
			        pw.println("<div class='card'>");
			        pw.println("<h3>Book Appointment</h3>");
			        pw.println("<p>Schedule an appointment with a doctor.</p>");
			        pw.println("<a href='http://localhost:1244/HospitalManagementSystem/BookAppoinment.html' class='btn'>Book Now</a>");
			        pw.println("</div>");

			        // View Appointments
			        pw.println("<div class='card'>");
			        pw.println("<h3>My Appointments</h3>");
			        pw.println("<p>View your booked appointments.</p>");
			        pw.println("<a href='viewPatientAppointments' class='btn'>View Appointments</a>");
			        pw.println("</div>");

			        // My Profile
			        pw.println("<div class='card'>");
			        pw.println("<h3>My Profile</h3>");
			        pw.println("<p>View your personal information.</p>");
			        pw.println("<a href='patientProfile' class='btn'>View Profile</a>");
			        pw.println("</div>");

			        pw.println("</div>");
			        pw.println("</div>");

			        pw.println("</body>");
			        pw.println("</html>");
			}
			else
			{
				pw.println("<p>Login Failed</p>");
				
			}
			
			
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
}
