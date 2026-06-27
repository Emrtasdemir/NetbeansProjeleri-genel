
import java.util.Scanner;


public class Test {
    public static void main(String[] args) {
         
      Scanner scanner = new Scanner(System.in);
      
      System.out.print("aracınız kaç kilometrede kac kurus yakıyor(örn:0,23kuruş):");
      double krs = scanner.nextDouble();
      
      System.out.print("kaç km yol gidilecek:");
      int km = scanner.nextInt();
        
      System.out.print("toplam tutar " + ( km * krs ) + "dır.");
      
        
    }
}
