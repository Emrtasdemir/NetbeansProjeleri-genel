
import java.util.Scanner;


public class Test {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Kilonuzu giriniz:");
        int kilo = scanner.nextInt();
        
        System.out.print("boyunuzu girin:(örnek: 1,72):");
        double boy = scanner.nextDouble();
        
        double bki = kilo / (boy * boy);
        
        System.out.println("Beden kitle indeksiniz:" + bki);
        
    }
}
