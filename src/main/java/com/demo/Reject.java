package com.demo;

import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Reject extends HttpServlet
{
	public void doPost(HttpServletRequest req,HttpServletResponse res)
	{
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con =  DriverManager.getConnection(
	                "jdbc:mysql://localhost:3306/doctors",
	                "root",
	                "Pass@123"
	        );
			
			
			
			String val=req.getParameter("request_id");
			
			int id=Integer.parseInt(val);
			
			PreparedStatement ps=con.prepareStatement("UPDATE Doctor_req SET dstatus='Rejected' WHERE req_id='"+id+"';");
			
			ps.executeUpdate();
			
			PrintWriter pw=res.getWriter();
			
			pw.println("<p>Rejected Successfully</p>");
			
			con.close();
			
		}
		catch(Exception e)
		{
//			e.printStackTrace();
			
			e.toString();
		}
		
	}
}

