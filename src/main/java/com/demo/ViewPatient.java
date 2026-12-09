package com.demo;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/viewPatient")
public class ViewPatient extends HttpServlet
{
 
	public void doGet(HttpServletRequest req,HttpServletResponse res) throws IOException
	{
		String name=req.getParameter("d_name");
		
		
		
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con =  DriverManager.getConnection(
	                "jdbc:mysql://localhost:3306/doctors",
	                "root",
	                "Pass@123"
	        );

				PreparedStatement ps=con.prepareStatement("SELECT * FROM Patient WHERE d_name='"+name+"'");
				ResultSet rs=ps.executeQuery();
				
				
						PrintWriter pw=res.getWriter();
						pw.println("<html>");
			            pw.println("<head>");
			            pw.println("<title>Patient Appointments</title>");

			            // CSS START
			            pw.println("<style>");

			            pw.println("* { margin:0; padding:0; box-sizing:border-box; font-family:Arial; }");

			            pw.println("body { background:#f1f5f9; padding:30px; }");

			            pw.println(".container { width:95%; margin:auto; background:white; padding:30px; border-radius:12px; box-shadow:0 4px 15px rgba(0,0,0,0.1); }");

			            pw.println("h2 { text-align:center; color:#1e40af; margin-bottom:25px; }");

			            pw.println("table { width:100%; border-collapse:collapse; }");

			            pw.println("th { background:#1e40af; color:white; padding:15px; }");

			            pw.println("td { padding:13px; text-align:center; border-bottom:1px solid #ddd; }");

			            pw.println("tr:hover { background:#f1f5f9; }");

			            pw.println(".back { display:inline-block; margin-top:25px; background:#2563eb; color:white; padding:12px 20px; text-decoration:none; border-radius:6px; }");

			            pw.println("</style>");
			            // CSS END

			            pw.println("</head>");

			            pw.println("<body>");

			            pw.println("<div class='container'>");

			            pw.println("<h2>Dr. " + name + " - Patient Appointments</h2>");

			            pw.println("<table>");

			            pw.println("<tr>");
			            pw.println("<th>Patient ID</th>");
			            pw.println("<th>Patient Name</th>");
			            pw.println("<th>Doctor Name</th>");
			            pw.println("<th>Appointment Date</th>");
			            pw.println("<th>Appointment Time</th>");
			            pw.println("<th>Reason</th>");
			            pw.println("</tr>");

			            boolean found = false;

			            // Display Patient Records
			            while(rs.next())
			            {
			                found = true;

			                pw.println("<tr>");

			                pw.println("<td>" + rs.getInt(1) + "</td>");

			                pw.println("<td>" + rs.getString(2) + "</td>");

			                pw.println("<td>" + rs.getString(3) + "</td>");

			                pw.println("<td>" + rs.getDate(4) + "</td>");

			                pw.println("<td>" + rs.getTime(5) + "</td>");

			                pw.println("<td>" + rs.getString(6) + "</td>");

			                pw.println("</tr>");
			            }

			            if(!found)
			            {
			                pw.println("<tr>");
			                pw.println("<td colspan='6'>No Appointments Found</td>");
			                pw.println("</tr>");
			            }

			            pw.println("</table>");

			            pw.println("<a class='back' href='javascript:history.back()'>Back</a>");

			            pw.println("</div>");

			            pw.println("</body>");
			            pw.println("</html>");

			            rs.close();
			            ps.close();
			            con.close();

			
		}catch(Exception e)
		{
//			e.printStackTrace();
			System.out.print(e.toString());
		}
		
	}
}
