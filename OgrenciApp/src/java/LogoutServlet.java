import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.*;

public class LogoutServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Oturumu sonlandır
        HttpSession session = request.getSession(false); // Oturum varsa al, yoksa null döner
        if (session != null) {
            session.invalidate(); // Oturumu geçersiz kıl
        }

        // Çıkış sonrası kullanıcıya yönlendirme ve mesaj gösterme
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<h2>Çıkış işlemi başarılı!</h2>");
        out.println("<a href='login.html'>Geri Dön</a>");
        out.println("</body></html>");
    }
}
