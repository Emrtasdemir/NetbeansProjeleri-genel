
import java.util.Scanner;


public class hipotenus {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        int kenar1;
        int kenar2;
        
        System.out.print("1.Kenari gir:");
        kenar1  = scanner.nextInt();
        
        System.out.print("2.Kenari gir:");
        kenar2 = scanner.nextInt();
        
        double h = Math.sqrt(kenar1 * kenar1 + kenar2 * kenar2);
        System.out.println("hipotenus:"  + h);
       
        
        
    }
}
