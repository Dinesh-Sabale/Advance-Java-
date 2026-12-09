package com.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class DocReg extends HttpServlet
{
	public void doPost(HttpServletRequest req,HttpServletResponse res)
	{
		String a,b,c,d,e;
		int f;
		a=req.getParameter("a1");
		b=req.getParameter("a2");
		c=req.getParameter("a3");
		f=Integer.parseInt(req.getParameter("a4"));
		d=req.getParameter("a5");
		e=req.getParameter("a6");
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/doctors","root","Pass@123");
			
			PreparedStatement ps=con.prepareStatement("insert into Doctor_req (dname,demail,dqf,dage,dpass,dcpass)values('"+a+"','"+b+"','"+c+"','"+f+"','"+d+"','"+e+"')");
			
			if(d.equals(e))
			{
				ps.executeUpdate();
				System.out.println("Login Success");
				res.sendRedirect("DocLogin.html");
			}
			else
			{
				System.out.println("Login Failed!");
			}
			
			System.out.println("Data Enterd");
		}catch(Exception x)
		{
			x.printStackTrace();
		}
	}
}
