package com.project.controller;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

import java.io.*;

import com.project.dao.*;

@WebServlet("/admin")

public class AdminServlet
extends HttpServlet {

protected void doPost(

HttpServletRequest req,

HttpServletResponse res

)

throws IOException {

try{

int id = Integer.parseInt(

req.getParameter("id")

);

String action =

req.getParameter(
"action"
);

new ComplaintDAO()

.updateStatus(
id,
action
);

res.sendRedirect(
"adminDashboard"
);

}

catch(Exception e){

e.printStackTrace();

}

}

}