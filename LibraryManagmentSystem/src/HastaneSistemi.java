import com.sun.source.tree.BreakTree;
import java.util.Scanner;

public class HastaneSistemi {

    public static void main(String[] args) {
        
    }
        String[] hastaKuyrugu = new String[10];
        int bas = 0; 
        int son = 0; 

     Scanner scanner = new Scanner(System.in);

       while(True){
      System.out.println("1. Hasta ekle");
            System.out.println("2. Hasta çıkar");
            System.out.println("3. Kuyruktaki hastaları göster");
            System.out.println("4. Çıkış");
            System.out.print("Seçiminizi yapın: ");
            int secim = scanner.nextInt();
            scanner.nextLine();
}
        if (secim == 1) {
                // Hasta ekleme
                if (son < hastaKuyrugu.length){
                    System.out.println("Hasta ismini girin:");
                    String hasta = Scanner.nextLine();
                    hastaKuyruğu[son]= hasta ;
                    son++;
                    System.out.println("Hasta eklendi" +hasta);
                } else{
                    System.out.println("Hasta sırası dolu !");
                }
                
                else if (secim == 2) {
                        if(bas < son){
                        System.out.println("Hasta çıkarıldı" +hastaKuyrugu[bas]);
                        hastaKuyrugu[bas]=null;
                        bas++;
                        
                        }else {
                        System.out.println("Uyruk bos");                            
                        }
                        
                }else if(secim == 3){
                        System.out.println("Kuyruktaki Hastaalar:");
                       for  (int i = bas   ; i < son ; i++ ){
                        System.out.println("Hasta Sırası" + hastaKuyrugu[i]);
                        }
                        }
                else if(Secim == 4){
                        System.out.println("Çıkış yapılıyor");
                        break;
                        }else{
                        System.out.println("Lütfen gecerl sayı aralıgi girin");
                        }
                       
    scanner.close();
}
