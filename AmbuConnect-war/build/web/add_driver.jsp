<%-- 
    Document   : add_driver
    Created on : 16 Sep 2025, 10:22:51 AM
    Author     : DYICT
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Add Page</title>
    </head>
    <body>
        <h1>Add Driver</h1>
        
        <form action="AddDriverServlet.do" method="POST">

            <label for="name">Full name:</label>
            <input type="text" id="name" name="name"required="">

            <label for="contact">Contact:</label>
            <input type="text" id="contact" name="contact" required="">

            <label for="available">available:</label>
            <input type="text" id="available" name="available" required="">

            <button type="submit">Add driver</button>
        </form>
         <p><a href="ListdriverServlet.do">back to driver List</a></p>
    </body>
</html>
