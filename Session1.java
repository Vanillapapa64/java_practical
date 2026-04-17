package SessionDemo;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
@WebServlet(urlPatterns = {"/Session1"})
public class Session1 extends HttpServlet {  
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException
 {
   String str = request.getParameter("t1");
   
   
   HttpSession sess1 = request.getSession();
   sess1.setAttribute("t1",str);
   response.sendRedirect("Session2");
   
 }

    
}
