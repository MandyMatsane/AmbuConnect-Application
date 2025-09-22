/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dyict.ac.za.bl;

import dyict.ac.za.entities.Driver;
import dyict.ac.za.session.DriverFacadeLocal;
import java.io.IOException;
import java.io.PrintWriter;
import javax.ejb.EJB;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class AddDriverServlet extends HttpServlet {

    @EJB
    DriverFacadeLocal df;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Driver driver = new Driver();

        //retrieve the varibles from the form
        String name = request.getParameter("name");
        String contact = request.getParameter("contact");
        String available = request.getParameter("available");
        
         //persist the patient on thne database
        df.create(driver);
        
        //set attribute of the patients
        request.setAttribute("diver", driver);
        
        //redirect
        RequestDispatcher disp = request.getRequestDispatcher("driver_added_success.jsp");
        disp.forward(request, response);
        

    }
}
