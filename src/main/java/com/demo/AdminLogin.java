package com.demo;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class AdminLogin extends HttpServlet
{
	public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException
	{
		String p,q;
		p=req.getParameter("p");
		q=req.getParameter("q");
		
		if("Admin".equals(p) && "admin@123".equals(q))
		{ 
			PrintWriter pw = res.getWriter();
			
	        pw.println("<!DOCTYPE html>");
	        pw.println("<html>");
	        pw.println("<head>");
	        pw.println("<title>Admin Dashboard</title>");
	
	        
	        pw.println("<style>");
	
	        pw.println("* {");
	        pw.println("margin: 0;");
	        pw.println("padding: 0;");
	        pw.println("box-sizing: border-box;");
	        pw.println("font-family: Arial, sans-serif;");
	        pw.println("}");
	
	        pw.println("body {");
	        pw.println("background-color: #f4f6f9;");
	        pw.println("}");
	
	        pw.println(".navbar {");
	        pw.println("background-color: #263544;");
	        pw.println("color: white;");
	        pw.println("padding: 20px 40px;");
	        pw.println("display: flex;");
	        pw.println("justify-content: space-between;");
	        pw.println("align-items: center;");
	        pw.println("}");
	
	        pw.println(".navbar h2 {");
	        pw.println("font-size: 24px;");
	        pw.println("}");
	
	        pw.println(".logout {");
	        pw.println("background-color: #e74c3c;");
	        pw.println("color: white;");
	        pw.println("padding: 10px 20px;");
	        pw.println("text-decoration: none;");
	        pw.println("border-radius: 5px;");
	        pw.println("}");
	
	        pw.println(".container {");
	        pw.println("padding: 40px;");
	        pw.println("}");
	
	        pw.println(".welcome {");
	        pw.println("margin-bottom: 30px;");
	        pw.println("}");
	
	        pw.println(".welcome h1 {");
	        pw.println("color: #263544;");
	        pw.println("margin-bottom: 10px;");
	        pw.println("}");
	
	        pw.println(".card {");
	        pw.println("background-color: white;");
	        pw.println("padding: 30px;");
	        pw.println("width: 300px;");
	        pw.println("border-radius: 10px;");
	        pw.println("box-shadow: 0 2px 10px rgba(0,0,0,0.1);");
	        pw.println("}");
	
	        pw.println(".card h3 {");
	        pw.println("margin-bottom: 15px;");
	        pw.println("color: #263544;");
	        pw.println("}");
	
	        pw.println(".card p {");
	        pw.println("color: #666;");
	        pw.println("margin-bottom: 20px;");
	        pw.println("}");
	
	        pw.println(".btn {");
	        pw.println("display: inline-block;");
	        pw.println("background-color: #007bff;");
	        pw.println("color: white;");
	        pw.println("padding: 12px 18px;");
	        pw.println("text-decoration: none;");
	        pw.println("border-radius: 5px;");
	        pw.println("}");
	
	        pw.println(".btn:hover {");
	        pw.println("background-color: #0056b3;");
	        pw.println("}");
	
	        pw.println("</style>");
	        pw.println("</head>");
	
	        // HTML Body
	        pw.println("<body>");
	
	        pw.println("<div class='navbar'>");
	        pw.println("<h2>Hospital Management System</h2>");
	        pw.println("<a href='adminLogout' class='logout'>Logout</a>");
	        pw.println("</div>");
	
	        pw.println("<div class='container'>");
	
	        pw.println("<div class='welcome'>");
	        pw.println("<h1>Welcome, Admin!</h1>");
	        pw.println("<p>Manage doctor registration requests.</p>");
	        pw.println("</div>");
	
	        pw.println("<div class='card'>");
	        pw.println("<h3>Doctor Registration Requests</h3>");
	        pw.println("<p>View and manage pending doctor registration requests.</p>");
	        pw.println("<a href='adminViewRequests' class='btn'>View Requests</a>");
	        pw.println("</div>");
	
	        pw.println("</div>");
	
	        pw.println("</body>");
	        pw.println("</html>");
		}
		else
		{
			PrintWriter pw=res.getWriter();
			
			pw.println("<p>Admin Login Failed</p>");
		}
		
		
	}
}
