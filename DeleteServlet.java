package com.project.controller;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

import java.io.*;

import com.project.dao.*;

@WebServlet("/delete")

public class DeleteServlet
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

new ComplaintDAO()

.deleteComplaint(id);

res.sendRedirect(

"adminDashboard"

);

}

catch(Exception e){

e.printStackTrace();

}

}

}