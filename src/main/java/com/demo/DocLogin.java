package com.demo;

import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class DocLogin extends HttpServlet
{
	public void doPost(HttpServletRequest req,HttpServletResponse res)
	{	
		String a=req.getParameter("x");
		String b=req.getParameter("y");
		
		
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con =  DriverManager.getConnection(
	                "jdbc:mysql://localhost:3306/doctors",
	                "root",
	                "Pass@123"
	        );
			
			
			PreparedStatement ps=con.prepareStatement("SELECT * FROM Doctor WHERE demail='"+a+"' AND dPass='"+b+"';");
			
			ResultSet rs=ps.executeQuery();
			
			
			if(rs.next())
			{
			    String doctorName = rs.getString("dname");

			    res.setContentType("text/html");

			    PrintWriter pw = res.getWriter();

			    pw.println("<html>");
			    pw.println("<head>");
			    pw.println("<title>Doctor Dashboard</title>");

			    // CSS START
			    pw.println("<style>");

			    pw.println("* { margin: 0; padding: 0; box-sizing: border-box; font-family: Arial; }");

			    pw.println("body { background-color: #f1f5f9; }");

			    pw.println(".header { background: #1e40af; color: white; padding: 22px 40px; display: flex; justify-content: space-between; }");

			    pw.println(".container { text-align: center; margin-top: 70px; }");

			    pw.println(".card { background: white; width: 450px; margin: 30px auto; padding: 40px; border-radius: 12px; box-shadow: 0 4px 15px rgba(0,0,0,0.1); }");

			    pw.println(".btn { display: block; background: #2563eb; color: white; padding: 15px; text-decoration: none; border-radius: 7px; }");

			    pw.println(".logout { background: #dc2626; color: white; padding: 10px 20px; text-decoration: none; border-radius: 5px; }");

			    pw.println("</style>");
			    // CSS END

			    pw.println("</head>");

			    pw.println("<body>");

			    pw.println("<div class='header'>");
			    pw.println("<h2>Doctor Dashboard</h2>");
			    pw.println("<a class='logout' href='doctorLogout'>Logout</a>");
			    pw.println("</div>");

			    pw.println("<div class='container'>");

			    pw.println("<h1>Welcome, Dr. " + rs.getString(2) + "!</h1>");

			    pw.println("<p>Manage your appointments here.</p>");

			    pw.println("<div class='card'>");	
			    pw.println("<h2>Doctor Panel</h2><br>");
			    
			    pw.println("<a class='btn' href='http://localhost:1244/HospitalManagementSystem/viewPatient?dname=" 
			            + java.net.URLEncoder.encode(doctorName, "UTF-8")
			            + "'>View Appointments</a>");
			    
			    pw.println("</div>");

			    pw.println("</div>");

			    pw.println("</body>");
			    pw.println("</html>");
			    
//				res.sendRedirect("http://localhost:3322/HospitalProject/DoctorDashBoard.html");
			}
			else
			{
				PrintWriter pw=res.getWriter();
				pw.println("<p style='color: red'>Login Failed</p>");
			}
			
			con.close();
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		
		
	}
}