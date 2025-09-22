<%-- 
    Document   : manage_drivers
    Created on : 16 Sep 2025, 10:36:19 AM
    Author     : DYICT
--%>

<%@page import="java.util.List"%>
<%@page import="dyict.ac.za.entities.Driver"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
        <link rel="stylesheet" type="text/css" href="css/manage_patient_style.css">
    </head>
    <body>
        <h1>Manage Drivers</h1>

        <div class="container">
            <p>Click <a href="add_patient.jsp">here</a> to add a patient</p>
        </div>

        <%
            List<Driver> dList = (List<Driver>) request.getAttribute("drivers");
            if (dList != null && !dList.isEmpty()) {
        %>
        <table>
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Action</th>
            </tr>
            <%
                for (Driver d : dList) {
            %>
            <tr>
                <td><%=d.getDriver_id()%></td>
                <td><%=d.getName()%></td>
                <td>
                    <form class="action-form" action="EditDriverServlet.do" method="GET">
                        <input type="hidden" name="id" value="<%=d.getDriver_id()%>">
                        <button type="submit" class="btn btn-edit">Edit</button>
                    </form>

                    <form class="action-form" action="DeleteDriverServlet.do" method="GET">
                        <input type="hidden" name="id" value="<%=d.getDriver_id()%>">
                        <button type="submit" class="btn btn-delete">Delete</button>
                    </form>

                </td>
            </tr>
            <%
                }
            %>
        </table>
        <%
        } else {
        %>

        <p>No Drivers found</p>

        <%
            }
        %>

    </body>
</html>
