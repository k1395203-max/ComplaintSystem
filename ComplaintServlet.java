package com.project.controller;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

import java.io.*;

import com.project.dao.*;

@WebServlet("/complaint")

public class ComplaintServlet
extends HttpServlet {

@Override

protected void doPost(

HttpServletRequest req,

HttpServletResponse res

)

throws IOException {

try{

Object u =

req.getSession()

.getAttribute(

"user"

);

if(u == null){

res.sendRedirect(

"login.html"

);

return;

}

int user =

(int) u;

new ComplaintDAO()

.addComplaint(

req.getParameter(

"title"

),

req.getParameter(

"description"

),

req.getParameter(

"anonymous"

)!=null,

Integer.parseInt(

req.getParameter(

"category"

)

),

user

);

res.sendRedirect(

"studentDashboard"

);

}

catch(Exception e){

e.printStackTrace();

res.getWriter()

.println(

"ERROR : "

+

e.getMessage()

);

}

}

@Override

protected void doGet(

HttpServletRequest req,

HttpServletResponse res

)

throws ServletException,

IOException {

res.setContentType(

"text/html"

);

PrintWriter out =

res.getWriter();

out.println(

"<html><head>"

);

out.println(

"<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css' rel='stylesheet'>"

);

out.println(

"<style>"

+

"body{background:#eef2ff;}"

+

".box{width:600px;margin:auto;margin-top:80px;}"

+

"</style>"

);

out.println(

"</head><body>"

);

out.println(

"<div class='container box'>"

);

out.println(

"<div class='card p-4 shadow'>"

);

out.println(

"<h2 class='text-center mb-4'>Submit Complaint</h2>"

);

out.println(

"<form action='complaint' method='post'>"

);

out.println(

"<input class='form-control mb-3' type='text' name='title' placeholder='Complaint Title' required>"

);

out.println(

"<textarea class='form-control mb-3' name='description' placeholder='Description'></textarea>"

);

out.println(

"<select class='form-select mb-3' name='category' required>"

);

out.println(

"<option value='1'>Academic</option>"

);

out.println(

"<option value='2'>Hostel</option>"

);

out.println(

"<option value='3'>Infrastructure</option>"

);

out.println(

"<option value='4'>Other</option>"

);

out.println(

"</select>"

);

out.println(

"<div class='form-check mb-3'>"

+

"<input class='form-check-input' type='checkbox' name='anonymous'>"

+

"<label class='form-check-label'>Anonymous</label>"

+

"</div>"

);

out.println(

"<button class='btn btn-primary w-100'>Submit Complaint</button>"

);

out.println(

"</form>"

);

out.println(

"</div></div></body></html>"

);

}

}