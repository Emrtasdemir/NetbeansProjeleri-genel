
import java.util.Scanner;


public class OrtHesaplama {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("1.vize notunu gir:");
        int vize1 = scanner.nextInt();
        
        System.out.print("2. vize notunu gir:");
        int vize2 = scanner.nextInt();
        
        System.out.print("Final notunu gir:");
        int finalnot = scanner.nextInt();
        
        System.out.print("okul ortalamanız:");
        double ortalama = scanner.nextDouble();
        
        double toplamNot = (vize1* 3/10.0 + vize2 * 3/10.0 + finalnot * 4/10.0);
        
        if (toplamNot >= 90 ) {
            System.out.println("AA ile gectiniz");
        }else if (toplamNot >= 80  && toplamNot < 90  ) {
            System.out.println("BB ile gectiniz");
        }else if (toplamNot >= 65 && toplamNot < 80) {
                System.out.println("CC ile gectiniz");
        }else if (toplamNot >=55  && toplamNot < 65 ) {
                System.out.println("DD ile geçtiniz");
                if(ortalama < 2.50 ){
                    System.out.println("Ortalamaniz dusuk dersi tekrar almayi dusunun");
                }
        }else {
            System.out.println("Kaldiniz");
        }
            
    }
}
