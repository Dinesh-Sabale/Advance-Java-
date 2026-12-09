
package com.demo;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class adminview extends HttpServlet {


    public void doGet(HttpServletRequest req,
                      HttpServletResponse res)
                      throws IOException {

        res.setContentType("text/html");

        PrintWriter pw = res.getWriter();

        pw.println("<html><head><title>Doctor Requests</title>");

        pw.println("<style>");
        pw.println("body{font-family:Arial;background:#f4f6f9;padding:30px;}");
        pw.println("table{width:100%;border-collapse:collapse;background:white;}");
        pw.println("th,td{padding:12px;border:1px solid #ddd;text-align:center;}");
        pw.println("th{background:#263544;color:white;}");
        pw.println(".approve{background:green;color:white;padding:8px;border:0;}");
        pw.println(".reject{background:red;color:white;padding:8px;border:0;}");
        pw.println("</style></head><body>");

        pw.println("<h2>Pending Doctor Requests</h2>");
        pw.println("<table>");

        pw.println("<tr>");
        pw.println("<th>ID</th>");
        pw.println("<th>Name</th>");
        pw.println("<th>Email</th>");
        pw.println("<th>Age</th>");
        pw.println("<th>Qualification</th>");
        pw.println("<th>Status</th>");
        pw.println("<th>Action</th>");
        pw.println("</tr>");

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/doctors",
                "root",
                "Pass@123"
            );

            String sql = "SELECT * FROM Doctor_req WHERE dstatus=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, "Pending");

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while(rs.next()) {

                found = true;

                int id = rs.getInt("req_id");

                pw.println("<tr>");

                pw.println("<td>" + id + "</td>");

                pw.println("<td>" + rs.getString("dname") + "</td>");

                pw.println("<td>" + rs.getString("demail") + "</td>");

                pw.println("<td>" + rs.getInt("dAge") + "</td>");

                pw.println("<td>" + rs.getString("dQF") + "</td>");

                pw.println("<td>" + rs.getString("dstatus") + "</td>");

                pw.println("<td>");

                pw.println("<form action='doctorApprove' method='post'>");

                pw.println("<input type='hidden' name='request_id' value='" + id + "'>");

                pw.println("<button class='approve' type='submit'>Approve</button>");

                pw.println("</form>");

                pw.println("<form action='doctorReject' method='post'>");

                pw.println("<input type='hidden' name='request_id' value='" + id + "'>");

                pw.println("<button class='reject' type='submit'>Reject</button>");

                pw.println("</form>");

                pw.println("</td>");

                pw.println("</tr>");
            }

            if(!found) {
                pw.println("<tr><td colspan='7'>No Pending Doctors Found</td></tr>");
            }

            rs.close();
            ps.close();
            con.close();

        }
        catch(Exception e) {

            e.printStackTrace();

            pw.println("<tr><td colspan='7'>Database Error: "
                       + e.getMessage() + "</td></tr>");
        }

        pw.println("</table>");
        pw.println("</body></html>");
   }
}
