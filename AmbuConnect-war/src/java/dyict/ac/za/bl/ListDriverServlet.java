package dyict.ac.za.bl;

import dyict.ac.za.entities.Driver;
import dyict.ac.za.entities.Patient;
import dyict.ac.za.session.DriverFacadeLocal;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import javax.ejb.EJB;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ListDriverServlet extends HttpServlet {

    @EJB
    DriverFacadeLocal df;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        List<Driver> drivers = df.findAll();

        request.setAttribute("drivers", drivers);

        RequestDispatcher disp = request.getRequestDispatcher("patientDashboard.jsp");
        disp.forward(request, response);
    }
}
