package com.project.controller;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

import java.io.*;

@WebServlet("/studentDashboard")

public class StudentDashboardServlet
extends HttpServlet {

protected void doGet(
HttpServletRequest req,
HttpServletResponse res)

throws IOException {

PrintWriter out =
res.getWriter();

out.println("<html><head>");

out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css' rel='stylesheet'>");

out.println("<style>");

out.println("body{background:#eef2ff;}");

out.println(".card-box{margin-top:100px;}");

out.println("</style>");

out.println("</head><body>");

out.println("<div class='container card-box'>");

out.println("<div class='card p-5 shadow'>");

out.println("<h1 class='text-center mb-4'>Student Dashboard</h1>");

out.println("<div class='d-grid gap-3'>");

out.println("<a href='complaint' class='btn btn-primary'>Give Complaint</a>");

out.println("<a href='myComplaints' class='btn btn-success'>View My Complaints</a>");

out.println("<a href='logout' class='btn btn-danger'>Logout</a>");

out.println("</div>");

out.println("</div>");

out.println("</div>");

out.println("</body></html>");

}
}