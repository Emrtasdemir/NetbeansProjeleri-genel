
package ders1;



public class Araba {
    final String marka="Volvo"; //final fonks. değiştirilemez değer için kullanılır
    String renk = "Siyah"; //burda normal tanımlayıp aşağıda kişiselleştirebiliriz
    String model;
    String beygirgücü;

   
    public static void main(String[] args) {
        Araba a1 = new Araba();
        a1.model = "Civic";
        a1.renk = "Beyaz";
        a1.beygirgücü ="110";
        System.out.println(a1.marka);
        System.out.println(a1.renk);
        System.out.println(a1.model);
        System.out.println(a1.beygirgücü);
        
        Araba a2 = new Araba();
        System.out.println(a2.marka);
        System.out.println(a2.renk);
        System.out.println(a2.model);
        System.out.println(a2.beygirgücü);
    }
    
}
