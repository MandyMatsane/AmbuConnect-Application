<%-- 
    Document   : adminDashboard
    Created on : 08 Sep 2025, 12:13:45 PM
    Author     : DYICT
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Admin Page</title>
    </head>
    <body>
        <h1>Admin Dashboard</h1>

        <h2>Welcome Admin!</h2>
        <ul>
            <li><a href="ListPatientServlet.do">Manage Patients</a></li>
            <li><a href="manage_paramedics.jsp">Manage Paramedics</a></li>
            <li><a href="manage_drivers.jsp">Manage Drivers</a></li>
            <li><a href="manage_ambulances.jsp">Manage Ambulances</a></li>
        </ul>

    </body>
</html>
