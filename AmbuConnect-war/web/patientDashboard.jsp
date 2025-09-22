<%-- 
    Document   : patientDashboard
    Created on : 12 Sep 2025, 11:56:37 AM
    Author     : DYICT
--%>

<%@page import="dyict.ac.za.entities.Paramedic"%>
<%@page import="dyict.ac.za.entities.Driver"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
        <link rel="stylesheet" type="text/css" href="css/patient_dashboard_style.css">
    </head>
    <body>
        <h1>Patient Dashboard</h1>

        <h2>Welcome Patient! </h2>

        <div class="container">
            <form action="RequestAmbulanceServlet.do" method="POST">
               
                <label for="driver">Select Driver:</label>
                <select name="driver_id" id="driver" required="">
                    <%
                        List<Driver> drivers = (List<Driver>) request.getAttribute("drivers");
                        if (drivers != null) {
                            for (Driver d : drivers) {
                    %>

                    <option value="<%=d.getDriver_id()%>"><%=d.getName()%></option>

                    <%
                            }
                        }
                    %>
                </select>

                <label for="paramedic">Select paramedic:</label>
                <select name="paramedic_id" id="paramedic" required="">
                    <%
                        List<Paramedic> paramedics = (List<Paramedic>) request.getAttribute("paramedics");
                        if (paramedics != null) {
                            for (Paramedic p : paramedics) {

                    %>

                    <option value="<%=p.getParamedic_id()%>"><%=p.getName()%></option>

                    <%
                            }
                        }
                    %>
                </select>

                <button type="submit" class="btn btn-request">Request Ambulance</button>
            </form>
        </div>

    </body>
</html>

