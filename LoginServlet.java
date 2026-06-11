package com.project.controller;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

import java.io.*;
import java.sql.ResultSet;

import com.project.dao.*;

@WebServlet("/login")

public class LoginServlet
extends HttpServlet {

 protected void doPost(
 HttpServletRequest req,
 HttpServletResponse res)

 throws IOException {

  try{

   ResultSet rs =
   new UserDAO().login(

   req.getParameter("username"),

   req.getParameter("password")

   );

   if(rs!=null){

    HttpSession s =
    req.getSession();

    s.setAttribute(
    "user",
    rs.getInt("user_id")
    );

    s.setAttribute(
    "role",
    rs.getString("role")
    );

    if(
    rs.getString("role")
    .equals("ADMIN")
    ){

     res.sendRedirect(
     "adminDashboard"
     );

    }

    else{

     res.sendRedirect(
     "studentDashboard"
     );

    }

   }

   else{

    res.getWriter()
    .println(
    "Invalid Login"
    );

   }

  }

  catch(Exception e){

   e.printStackTrace();

  }

 }

}