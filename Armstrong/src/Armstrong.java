
import java.util.Scanner;


public class Armstrong {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Bir sayi girin: ");
        int sayi = scanner.nextInt();
        
        System.out.print("Basamak sayisi:");
        int basamakSayisi = scanner.nextInt();
        
        int gecici = sayi;
        int toplam = 0 ;
        
        do {            
            int basamakDegeri = gecici % 10; 
            gecici /= 10 ;
            
            toplam += Math.pow(basamakDegeri, basamakSayisi);
             
        } while (gecici > 0 );
        if(sayi == toplam){
            System.out.println("Bu bir armstrong sayidir.");
        }else{
            System.out.println("Bu bir armstrong sayi degil.");
        }
    }
}
