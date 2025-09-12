<%-- 
    Document   : manage_patients
    Created on : 08 Sep 2025, 1:36:34 PM
    Author     : DYICT
--%>

<%@page import="java.util.List"%>
<%@page import="dyict.ac.za.entities.Patient"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Manage Patients</title>
        <link rel="stylesheet" type="text/css" href="css/manage_patient_style.css">

    </head>
    <body>
        <h1>Manage Patients</h1>

        <div class="container">
            <p>Click <a href="add_patient.jsp">here</a> to add a patient</p>
        </div>

        <%
            List<Patient> pList = (List<Patient>) request.getAttribute("patients");
            if (pList != null && !pList.isEmpty()) {
        %>
        <table>
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Action</th>
            </tr>
            <%
                for (Patient p : pList) {
            %>
            <tr>
                <td><%=p.getPatient_id()%></td>
                <td><%=p.getName()%></td>
                <td>
                    <form class="action-form" action="EditPatientServlet.do" method="GET">
                        <input type="hidden" name="id" value="<%=p.getPatient_id()%>">
                        <button type="submit" class="btn btn-edit">Edit</button>
                    </form>

                    <form class="action-form" action="DeletePatientServlet.do" method="GET">
                        <input type="hidden" name="id" value="<%=p.getPatient_id()%>">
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

        <p>No patients found</p>

        <%
            }
        %>

    </body>
</html>
