package com.demo;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;


import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class PtReg extends HttpServlet
{
 
	public void doPost(HttpServletRequest req,HttpServletResponse res) throws IOException
	{
		String name=req.getParameter("pName");
		
		String email=req.getParameter("pEmail");
		
		String age=req.getParameter("pAge");
		
		String Gender=req.getParameter("pGender");
		
		String mob=req.getParameter("pMob");
		
		String Add=req.getParameter("pAddress");
		
		String pass=req.getParameter("pass");
		
		String cPass=req.getParameter("cpass");
		
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con =  DriverManager.getConnection(
	                "jdbc:mysql://localhost:3306/doctors",
	                "root",
	                "Pass@123"
	        );
			
			
			if(pass.equals(cPass))
			{
				PreparedStatement ps=con.prepareStatement("INSERT INTO Patient_Reg(p_name,p_email,p_Age,p_Gender,p_Mob,p_Add,pass,cPass)VALUES('"+name+"','"+email+"','"+age+"','"+Gender+"','"+mob+"','"+Add+"','"+pass+"','"+cPass+"');");
				ps.executeUpdate();
			}
			else
			{
				PrintWriter pw=res.getWriter();
				
				pw.println("<p>Please Check the Pass And Confirm Pass</p>");
			}
			
			con.close();
			
		}catch(Exception e)
		{
//			e.printStackTrace();
			System.out.print(e.toString());
		}
		
	}
}
