
import java.util.Scanner;


public class örn1 {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        System.out.println("Dizinin boyutunu girin:");
        int n = scanner.nextInt();
    
        int[] dizi = new int[n];
        System.out.print("Dizi elemanlarini gir:");
          for(int i =0 ; i <n ; i++){
              System.out.println("Eleman" + (i + 1) + ":" );
              dizi[i] = scanner.nextInt();
    }
    
        int enBuyuk = dizi[0];
        int enKucuk = dizi[0];
        
        for(int i= 1  ; i < n ; i++){
            if (dizi[i] > enBuyuk) {
            enBuyuk = dizi[i];
            } 
            if(dizi[i] < enKucuk ){
                enKucuk= dizi[i];
            }
    
    }
    int fark = enBuyuk - enKucuk;
    
        System.out.println("En buyuk sayi:" + enBuyuk);
        System.out.println("En kucuk Sayi: " + enKucuk);
        System.out.println("Arasindaki fark: " + fark);
    }    
    
}
