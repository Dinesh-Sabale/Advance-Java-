package com.demo;

import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Approve extends HttpServlet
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
			
			
		
			
			
			PreparedStatement ps=con.prepareStatement("SELECT * FROM Doctor_req WHERE req_id='"+id+"';");
			
			ResultSet rs=ps.executeQuery();
			
			PrintWriter pw=res.getWriter();
			
			if(rs.next())
			{
				PreparedStatement pst=con.prepareStatement("INSERT INTO Doctor(dname,demail,dAge,dQF,dPass,dCpass) VALUES('"+rs.getString(2)+"','"+rs.getString(3)+"','"+rs.getInt(4)+"','"+rs.getString(5)+"','"+rs.getString(6)+"','"+rs.getString(7)+"')");
				pst.executeUpdate();
				
				
				
				pw.println("<p>Approved Succesfully</p>");
				
				PreparedStatement psy=con.prepareStatement("UPDATE Doctor_req SET dstatus='Approved' WHERE req_id='"+id+"';");
				psy.executeUpdate();
			}
			else
			{
				pw.println("<p>Data did not Store in Doctor</p>");
			}	
			
			con.close();
			
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
			System.out.print(e.toString());
		}
	}
}
