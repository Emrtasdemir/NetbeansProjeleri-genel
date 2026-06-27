
import java.util.Scanner;


public class Giris {
    public boolean giris(Hesap hesap){
        Scanner scanner = new Scanner(System.in);
        
        String isim;
        String parola;
        
            System.out.print("Kullanici adi: " );
            isim = scanner.nextLine();
            
            System.out.print("Parola: ");
            parola= scanner.nextLine();
            
            /* !!!!!!!!!!
            kullanıcı adi parola hatalı gırınce giris basarılı dıyor ona bak
            */
            
            if (hesap.getIsim(isim).equals(isim) && hesap.getParola(parola).equals(parola)) {
              //  System.out.println("Giris Basarili.");
                return true;
            }else{
                // System.out.println("Giris Basarisiz.!");
                return false;
            }
            
            
       
    }
}
