/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dyict.ac.za.bl;

import dyict.ac.za.entities.Driver;
import dyict.ac.za.entities.Paramedic;
import dyict.ac.za.session.DriverFacadeLocal;
import dyict.ac.za.session.ParamedicFacadeLocal;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import javax.ejb.EJB;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ListUsersServlet extends HttpServlet {

    @EJB
    ParamedicFacadeLocal pd;
    @EJB
    DriverFacadeLocal df;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        List<Driver> drivers = df.findAll();
        List<Paramedic> paramedics = pd.findAll();

        request.setAttribute("drivers", drivers);
        request.setAttribute("paramedics", paramedics);

        RequestDispatcher dispatcher = request.getRequestDispatcher("patientDashboard.jsp");
        dispatcher.forward(request, response);
    }

}
