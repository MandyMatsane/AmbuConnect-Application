package dyict.ac.za.bl;

import dyict.ac.za.entities.Patient;
import dyict.ac.za.session.PatientFacadeLocal;
import java.io.IOException;
import java.io.PrintWriter;
import javax.ejb.EJB;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class DeletePatientServlet extends HttpServlet {

    @EJB
    PatientFacadeLocal pf;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String idStr = request.getParameter("id");
        
        try {
            int id = Integer.parseInt(idStr);
            Patient patient = pf.find(id);
            
            if (patient != null) {
                pf.remove(patient);                
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid patient ID:" + idStr);
        }
        response.sendRedirect("ListPatientServlet.do");
    }
}
