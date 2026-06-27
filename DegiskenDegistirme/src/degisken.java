
import java.util.Scanner;


public class degisken {
    public static void main(String[] args) {
        
    Scanner scanner = new Scanner(System.in);
    int sayi1;
    int sayi2;
    
    System.out.print("1.sayiyi girin:");
    sayi1 = scanner.nextInt();
    
    System.out.print ("2.sayiyi girin:");
    sayi2 = scanner.nextInt();
    
    int gecici = sayi1;
    sayi1 = sayi2 ;
    sayi2 = gecici;
    
    System.out.println("degistikten sonra....");
    System.out.println("Birinci sayi:" + sayi1 + "  Ikinci sayi:" + sayi2);
    
    scanner.close();
   }
}
