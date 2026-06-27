
import java.util.Scanner;


public class Faiz {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        System.out.println("Bankamıza Hosgeldiniz. Faiz orani %6..");
        System.out.print("Ana para miktari:");
        int anapara = scanner.nextInt();
        
        System.out.print("Kac yil vadeli yatiracaksiniz. (1 - 9 arasi bir deger girin):");
        int yil = scanner.nextInt();
        if( yil >9 || yil < 1 ){
            System.out.println("Hatalı giris yaptiniz..");
            return; 
        }
        
        double toplampara = anapara;
        double faiz = 0.06;
        
        for( int i = 1 ; i <= yil ; i++ ){
            toplampara = (toplampara * faiz) + toplampara;
            System.out.println(i + "Yilin sonunda olusan para miktari: " + toplampara);
        }
        
        
        
                
    }
}
