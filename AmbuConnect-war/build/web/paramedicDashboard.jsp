<%-- 
    Document   : paramedicDashboard
    Created on : 10 Sep 2025, 1:53:46 PM
    Author     : DYICT
--%>

<%@page import="dyict.ac.za.entities.Paramedic"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Paramedic Page</title>
    </head>
    <body>
        <h1>Welcome, Paramedic!</h1>

    <h2>List of Paramedics</h2>
    <div>
        <%
            List<Paramedic> paramedics = (List<Paramedic>) request.getAttribute("paramedics");
            if (paramedics != null && !paramedics.isEmpty()) {
        %>
            <table border="1" cellpadding="10" cellspacing="0">
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Name</th>
                        <th>Contact</th>
                    </tr>
                </thead>
                <tbody>
                    <%
                        for (Paramedic p : paramedics) {
                    %>
                    <tr>
                        <td><%= p.getParamedic_id() %></td>
                        <td><%= p.getName() %></td>
                        <td><%= p.getPhone_number() %></td>
                    </tr>
                    <%
                        }
                    %>
                </tbody>
            </table>
        <%
            } else {
        %>
            <p>No paramedics found.</p>
        <%
            }
        %>
    </div>

    </body>
</html>

