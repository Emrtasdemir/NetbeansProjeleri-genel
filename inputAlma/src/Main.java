
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
       Scanner scanner = new Scanner(System.in);
       
        System.out.print("Sayi gir:");
        
        if(scanner.hasNextInt()){          
           int sayi = scanner.nextInt();
           System.out.println("Sayi=" + sayi);
           
       }else{
           System.out.println("Lutfen sayi gir:");
       }
      
    }
}
