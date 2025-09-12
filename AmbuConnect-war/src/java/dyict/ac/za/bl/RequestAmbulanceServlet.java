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

        int user_id = Integer.parseInt(request.getParameter("user_id"));
        int patient_id = Integer.parseInt(request.getParameter("patient_id"));
        int driver_id = Integer.parseInt(request.getParameter("driver_id"));
        int paramedic_id = Integer.parseInt(request.getParameter("paramedic_id"));

        User user = ul.find(user_id);
        Patient patient = pfl.find(patient_id);
        Driver driver = dl.find(driver_id);
        Paramedic paramedic = pl.find(paramedic_id);

        //build ambulance request
        Ambulance ambulance = new Ambulance();
        
        ambulance.setPatient(patient);
        ambulance.setDriver(driver);
        ambulance.setParamedic(paramedic);
        ambulance.setCurrentLat(0.0);
        ambulance.setCurrentLng(0.0);

        String status = "OnTrip";
        ambulance.setStatus(status);

        //persist to the database
        al.create(ambulance);
        
        //redirect to the sucess page
        response.sendRedirect("request_success.jsp");

    }

}
