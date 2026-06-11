package com.project.controller;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

import java.io.*;
import java.sql.*;

import com.project.dao.*;

@WebServlet("/adminDashboard")

public class ViewComplaintsServlet
extends HttpServlet {

 protected void doGet(
 HttpServletRequest req,
 HttpServletResponse res)

 throws IOException {

  if(req.getSession(false)==null){

   res.sendRedirect(
   "login.html"
   );

   return;

  }

  PrintWriter out=
  res.getWriter();

  out.println(
  "<html><head>"
  );

  out.println(

  "<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css' rel='stylesheet'>"

  );

  out.println(
  "<link href='style.css' rel='stylesheet'>"
  );

  out.println(
  "</head><body class='bg-light'>"
  );

  out.println(
  "<div class='container mt-4'>"
  );

  out.println(
  "<h3>Admin Dashboard</h3>"
  );

  out.println(

  "<a href='logout' class='btn btn-danger mb-3'>Logout</a><br><br>"

  );

  out.println(

  "<table class='table table-bordered table-striped'>"

  );

  try{

   ResultSet rs=

   new ComplaintDAO()
   .getAllComplaints();

   while(rs.next()){

    out.println("<tr>");

    out.println(
    "<td>"
    +

    rs.getInt("id")

    +

    "</td>"
    );

    out.println(
    "<td>"
    +

    rs.getString("title")

    +

    "</td>"
    );

    out.println(
    "<td>"
    +

    rs.getString(
    "category_name"
    )

    +

    "</td>"
    );

    out.println(
    "<td>"
    +

    rs.getString(
    "status"
    )

    +

    "</td>"
    );

    out.println("<td>");

    out.println(

    "<form action='admin' method='post'>"

    );

    out.println(

    "<input type='hidden' name='id' value='"

    +

    rs.getInt("id")

    +

    "'>"

    );

    out.println(
    "<select name='action'>"
    );

    out.println(

    "<option value='APPROVED'>Approve</option>"

    );

    out.println(

    "<option value='REJECTED'>Reject</option>"

    );

    out.println(
    "</select>"
    );

    out.println(

    "<button class='btn btn-success btn-sm'>Update</button>"

    );

    out.println(
    "</form>"
    );

    out.println(

    "<form action='delete' method='post'>"

    );

    out.println(

    "<input type='hidden' name='id' value='"

    +

    rs.getInt("id")

    +

    "'>"

    );

    out.println(

    "<button class='btn btn-danger btn-sm'>Delete</button>"

    );

    out.println(
    "</form>"
    );

    out.println(
    "</td></tr>"
    );

   }

  }

  catch(Exception e){

   e.printStackTrace();

  }

  out.println(
  "</table></div></body></html>"
  );

 }

}