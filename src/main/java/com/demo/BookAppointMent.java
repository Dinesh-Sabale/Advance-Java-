
package com.demo;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/BookAppointMent")

public class BookAppointMent extends HttpServlet {

    public void doGet(HttpServletRequest req,
            HttpServletResponse res)
            throws ServletException, IOException {
    	
        PrintWriter pw = res.getWriter();

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/doctors",
                    "root",
                    "Pass@123"
            );

            PreparedStatement ps = con.prepareStatement(
                    "SELECT did, dname FROM Doctor"
            );

            ResultSet rs = ps.executeQuery();

            pw.print("[");

            boolean first = true;

            while(rs.next()) {

                if(!first) {
                    pw.print(",");
                }

                String name = rs.getString(2);

                
                pw.print("{");

                pw.print("\"id\":" + rs.getInt(1) + ",");

                pw.print("\"name\":\"" + name + "\"");

                pw.print("}");

                first = false;
            }

            pw.print("]");

            rs.close();
            ps.close();
            con.close();

        }

        catch(Exception e) {

            System.out.println(e.getMessage());
        }
    }
    
    
    public void doPost(HttpServletRequest req,
            HttpServletResponse res)
            throws ServletException, IOException {

        String pName = req.getParameter("pName");
        String d_name = req.getParameter("d_name");
        String aDate = req.getParameter("appointmentDate");
        String aTime = req.getParameter("appointmentTime");
        String reason = req.getParameter("reason");
        
        
        try
        {
        	Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con =  DriverManager.getConnection(
	                "jdbc:mysql://localhost:3306/doctors",
	                "root",
	                "Pass@123"
	        );
			
			PreparedStatement ps =con.prepareStatement("INSERT INTO Patient(p_name,d_name,a_date,a_time,reason)VALUES('"+pName+"','"+d_name+"','"+aDate+"','"+aTime+"','"+reason+"');");
			
			ps.executeUpdate();
			
			PrintWriter pw=res.getWriter();
			
			pw.println("<p>Patient Appointment Add Successful</p>");
			
			
        }catch(Exception e)
        {
        	e.printStackTrace();
        }

    }
}
