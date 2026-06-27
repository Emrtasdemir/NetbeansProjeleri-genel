import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String kullanici = request.getParameter("kullanici");

        if (kullanici != null && !kullanici.isEmpty()) {
            HttpSession session = request.getSession();
            session.setAttribute("kullanici", kullanici);
            response.sendRedirect("ogrenciEkle.html");
        } else {
            response.sendRedirect("Login.html");
        }
    }
}

