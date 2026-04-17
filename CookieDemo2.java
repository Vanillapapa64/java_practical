package SessionDemo;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "CookieDemo2", urlPatterns = {"/CookieDemo2"})
public class CookieDemo2 extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
      Cookie co[] = request.getCookies();
      String str = null;
      for (Cookie c:co)
      {
          if(c.getName().equals("t1"))
          {
              str = c.getValue();
          }
      }
    PrintWriter out = response.getWriter();
    out.print("Welcome "+str);
    }
}