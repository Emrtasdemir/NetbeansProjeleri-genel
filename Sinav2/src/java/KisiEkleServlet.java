/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.List;
import org.eclipse.jdt.internal.compiler.lookup.InferenceContext18;

/**
 *
 * @author pc
 */
@WebServlet(urlPatterns = {"/KisiEkle"})
public class KisiEkleServlet extends HttpServlet {

    public static List<Kisi> KisilerListesi=new ArrayList<>();

    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String isim=request.getParameter("isim");
        String not1=request.getParameter("phone");
        String not2=request.getParameter("phone");
        //Kişi eklemeden önce isim ve telefon bilgisinin boş olup olmadığı kontrol edilmelidir.
        
        Kisi k=new Kisi(isim, not1 ,not2);
        KisilerListesi.add(k);
        //kişi kaydetme sonrası KisiListesi servleti veya anasayfa ekranı açılabilir:
        response.sendRedirect("KisiListesi");
        //response.sendRedirect("index.html");
    }
   

}

