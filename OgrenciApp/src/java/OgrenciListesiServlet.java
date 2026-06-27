import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/OgrenciListesiServlet")
public class OgrenciListesiServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession();
        List<OgrenciEkleServlet.Ogrenci> ogrenciler = (List<OgrenciEkleServlet.Ogrenci>) session.getAttribute("ogrenciler");

        out.println("<html><body>");
        out.println("<h2>Öğrenci Listesi</h2>");

        if (ogrenciler == null || ogrenciler.isEmpty()) {
            out.println("<p>Henüz öğrenci eklenmedi.</p>");
        } else {
            out.println("<ul>");
            for (OgrenciEkleServlet.Ogrenci ogr : ogrenciler) {
                out.println("<li>" + ogr.getAd() + " - " + ogr.getNumara() + "</li>");
            }
            out.println("</ul>");
        }

        out.println("<br><a href='ogrenciEkle.html'>Geri Dön</a>");
        out.println("</body></html>");
    }
}
