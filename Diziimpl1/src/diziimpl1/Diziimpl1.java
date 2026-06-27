/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package diziimpl1;

/**
 *
 * @author emir_
 */
public class Diziimpl1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Dizi d = new Dizi(10);
       
       d. yazdir();
       
       d.ekle(6);
       d.ekle(4);
       d.ekle(3);
       d.ekle(2);
       d.ekle(1);
       d.ekle(5);
       d.ekle(9);
       d.ekle(7);
       d.ekle(12);
       d.ekle(20);
       d.ekle(18);
       
       d.yazdir();
       
       d.sil(5);
       
       d.yazdir();
       
       d.guncelle(20, 200);
       
       d.yazdir();
       // System.out.println(d.arama(9));
       

    }
    
}
