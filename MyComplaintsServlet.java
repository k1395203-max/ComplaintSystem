package com.project.controller;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

import java.io.*;
import java.sql.*;

import com.project.dao.*;

@WebServlet("/myComplaints")

public class MyComplaintsServlet
extends HttpServlet {

protected void doGet(

HttpServletRequest req,

HttpServletResponse res

)

throws IOException {

Object u =
req.getSession()
.getAttribute("user");

if(u==null){

res.sendRedirect(
"login.html"
);

return;

}

int user =
(int)u;

PrintWriter out =
res.getWriter();

out.println("<html><head>");

out.println(
"<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css' rel='stylesheet'>"
);

out.println("</head>");

out.println(
"<body class='bg-light'>"
);

out.println(
"<div class='container mt-5'>"
);

out.println(
"<div class='card p-4 shadow'>"
);

out.println(
"<h2 class='mb-4'>My Complaints</h2>"
);

out.println(
"<table class='table table-bordered'>"
);

out.println(
"<tr>"
+
"<th>Title</th>"
+
"<th>Status</th>"
+
"</tr>"
);

try{

Connection con =
DBConnection
.getConnection();

PreparedStatement ps =

con.prepareStatement(

"SELECT title,status FROM complaints WHERE user_id=?"

);

ps.setInt(
1,
user
);

ResultSet rs =
ps.executeQuery();

while(rs.next()){

out.println(
"<tr>"
);

out.println(
"<td>"
+
rs.getString(
"title"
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

out.println(
"</tr>"
);

}

}

catch(Exception e){

e.printStackTrace();

}

out.println(
"</table>"
);

out.println(
"<a href='studentDashboard' class='btn btn-primary'>Back</a>"
);

out.println(
"</div></div></body></html>"
);

}
}