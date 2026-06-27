
import java.util.Scanner;


public class Maks {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Birinci sayi girin:");
        int a= scanner.nextInt();
        
        System.out.print("İkinci sayi girin:");
        int b=scanner.nextInt();
        
        System.out.print("Ücuncu sayi girin:");
        int c= scanner.nextInt();
        
        int maks = -1;
        
        if ( a >= b && a >= c) {
            maks=a;
            
        }else if(b>=c && b>=a){
            maks=b;
            
        }else{
            maks=c;
        }
        System.out.print("Maks sayi:" + maks);
        
    }
    
}
