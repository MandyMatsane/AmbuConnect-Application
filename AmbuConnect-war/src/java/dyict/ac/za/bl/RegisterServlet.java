package dyict.ac.za.bl;

import dyict.ac.za.entities.Driver;
import dyict.ac.za.entities.Paramedic;
import dyict.ac.za.entities.Patient;
import dyict.ac.za.entities.User;
import dyict.ac.za.session.DriverFacadeLocal;
import dyict.ac.za.session.ParamedicFacadeLocal;
import dyict.ac.za.session.PatientFacadeLocal;
import dyict.ac.za.session.UserFacadeLocal;
import java.io.IOException;
import java.io.PrintWriter;
import javax.ejb.EJB;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author DYICT
 */
public class RegisterServlet extends HttpServlet {

    @EJB
    UserFacadeLocal us;

    @EJB
    DriverFacadeLocal dd;

    @EJB
    PatientFacadeLocal pp;
    
    @EJB ParamedicFacadeLocal pd;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        User user = new User();
        Driver driver = new Driver();
        Patient patient = new Patient();
        Paramedic paramedic = new Paramedic();

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String phone_number = request.getParameter("phone_number");
        String password = request.getParameter("password");
        String role = request.getParameter("role");

        //set user attributes
        user.setName(name);
        user.setEmail(email);
        user.setPhoneNumber(phone_number);
        user.setPasswordHash(password);
        user.setRole(role);
        
        //set driver the attributes
        driver.setName(name);
        driver.setPhone_number(phone_number);
        driver.setAvailable(true);
        
        //set patient the attributes
        patient.setName(name);
        patient.setContact(name);
        //patient.setAddress(role);
        
        //set paramedic the attributes
        paramedic.setName(name);
        paramedic.setPhone_number(phone_number);
        paramedic.setAvailable(true);
                
        //persist to the databsae
        us.create(user);

        dd.create(driver);
        pp.create(patient);
        pd.create(paramedic);

        //set the user attribute        
        request.setAttribute("user", user);
        request.setAttribute("driver", driver);
        request.setAttribute("patient", patient);

        //redirect
        RequestDispatcher disp = request.getRequestDispatcher("register_success.jsp");
        disp.forward(request, response);
    }

}
