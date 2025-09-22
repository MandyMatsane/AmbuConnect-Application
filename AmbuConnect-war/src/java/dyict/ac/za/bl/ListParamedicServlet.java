package dyict.ac.za.bl;

import dyict.ac.za.entities.Driver;
import dyict.ac.za.entities.Paramedic;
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

public class ListParamedicServlet extends HttpServlet {

    @EJB ParamedicFacadeLocal pd;
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        List<Paramedic> paramedics = pd.findAll();

        request.setAttribute("paramedics", paramedics);

        RequestDispatcher disp = request.getRequestDispatcher("patientDashboard.jsp");
        disp.forward(request, response);
    }

}
