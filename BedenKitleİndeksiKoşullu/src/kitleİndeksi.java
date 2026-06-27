
import java.util.Scanner;


public class kitleİndeksi {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        System.out.print("Boyunuzu Girin:");
        double boy = scanner.nextDouble();
        
        System.out.print("Kilonuzu Girin:");
        int kilo = scanner.nextInt();
        
        double bki = (kilo / (boy * boy));
        
        System.out.println("Beden Kitle İndeksi: " + bki);
        
        if(bki < 18.5){
        System.out.println("Zayıf");
        }
        else if( bki >= 18.5 && bki < 25) {
                System.out.print("İdeal");
                }
        else if( bki >=25 && bki < 30){
                System.out.println("Sisman");
        }
        else{
                System.out.println("Obez");
    }
    
        
        
        
         
    }
}
