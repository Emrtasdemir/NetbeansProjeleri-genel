import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/OgrenciEkleServlet")
public class OgrenciEkleServlet extends HttpServlet {

    public static class Ogrenci {
        String ad;
        String numara;

        public Ogrenci(String ad, String numara) {
            this.ad = ad;
            this.numara = numara;
        }

        public String getAd() {
            return ad;
        }

        public String getNumara() {
            return numara;
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String ad = request.getParameter("ad");
        String numara = request.getParameter("numara");

        HttpSession session = request.getSession();

        // Oturumda daha önce eklenmiş öğrenci listesi var mı kontrol et
        List<Ogrenci> ogrenciler = (List<Ogrenci>) session.getAttribute("ogrenciler");
        if (ogrenciler == null) {
            ogrenciler = new ArrayList<>();
        }

        // Yeni öğrenci ekle
        ogrenciler.add(new Ogrenci(ad, numara));

        // Listeyi tekrar oturuma koy
        session.setAttribute("ogrenciler", ogrenciler);

        response.sendRedirect("ogrenciEkle.html");
    }
}
