package dyict.ac.za.bl;

import dyict.ac.za.entities.Ambulance;
import dyict.ac.za.entities.Driver;
import dyict.ac.za.entities.Paramedic;
import dyict.ac.za.entities.Patient;
import dyict.ac.za.entities.User;
import dyict.ac.za.session.AmbulanceFacadeLocal;
import dyict.ac.za.session.DriverFacadeLocal;
import dyict.ac.za.session.ParamedicFacadeLocal;
import dyict.ac.za.session.PatientFacadeLocal;
import dyict.ac.za.session.UserFacadeLocal;
import java.io.IOException;
import javax.ejb.EJB;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class RequestAmbulanceServlet extends HttpServlet {

    @EJB
    AmbulanceFacadeLocal al;

    @EJB
    DriverFacadeLocal dl;

    @EJB
    ParamedicFacadeLocal pl;

    @EJB
    UserFacadeLocal ul;

    @EJB
    PatientFacadeLocal pfl;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    User user = (User) request.getSession().getAttribute("user");
    if (user == null) {
        request.setAttribute("error", "You must log in first.");
        request.getRequestDispatcher("login.jsp").forward(request, response);
        return;
    }

    // Assuming User has Patient relationship or fetch patient by user ID
    Patient patient = pfl.find(user.getId());
    if (patient == null) {
        request.setAttribute("error", "Patient record not found.");
        request.getRequestDispatcher("error.jsp").forward(request, response);
        return;
    }

    String driverIdStr = request.getParameter("driver_id");
    String paramedicIdStr = request.getParameter("paramedic_id");

    try {
        int driver_id = Integer.parseInt(driverIdStr);
        int paramedic_id = Integer.parseInt(paramedicIdStr);

        Driver driver = dl.find(driver_id);
        Paramedic paramedic = pl.find(paramedic_id);

        if (driver == null || paramedic == null) {
            request.setAttribute("error", "Driver or Paramedic not found.");
            request.getRequestDispatcher("error.jsp").forward(request, response);
            return;
        }

        // Mark driver and paramedic unavailable
        driver.setAvailable(false);
        dl.edit(driver);
        paramedic.setAvailable(false);
        pl.edit(paramedic);

        Ambulance ambulance = new Ambulance();
        ambulance.setPatient(patient);
        ambulance.setDriver(driver);
        ambulance.setParamedic(paramedic);
        ambulance.setCurrentLat(0.0);
        ambulance.setCurrentLng(0.0);
        ambulance.setStatus("Requested");

        al.create(ambulance);

        request.getRequestDispatcher("request_success.jsp").forward(request, response);

    } catch (NumberFormatException e) {
        request.setAttribute("error", "Invalid driver or paramedic ID.");
        request.getRequestDispatcher("error.jsp").forward(request, response);
    }
}


}
