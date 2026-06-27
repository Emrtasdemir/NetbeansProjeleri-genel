
import java.util.Scanner;


public class Atm {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int bakiye = 1000;
        String islemler = "1.Bakiye\n"
                + "2.Para Cekme\n"
                + "3.Para Yatirma\n"
                + "Cikis icin q basiniz." ;
        
        System.out.println("************");
        System.out.println(islemler);
        System.out.println("************");
                
        while (true) {
            System.out.print("\nislem seciniz:");
            String islem = scanner.nextLine();
            
            if(islem.equals("q")){
                System.out.println("islemden cikiliyor...");
                break;
            }else if(islem.equals("1")){
                System.out.print("Bakiye= " + bakiye);
                
            }else if(islem.equals("2")){
                System.out.print("Cekmek istediginiz tutar:");
                int tutar = scanner.nextInt();
                scanner.nextLine();
                
                if (bakiye - tutar < 0) {
                    System.out.print("Bakiye yetersiz...! Bakiyeniz: " + bakiye );
                    
                }else{
                    bakiye -= tutar ;
                    System.out.print("Yeni bakiyeniz:" +bakiye);
                }
                
                
            }else if(islem.equals("3")){
                System.out.print("Yatırmak istediginiz tutar:");
                int tutar = scanner.nextInt();
                scanner.nextLine();
                bakiye += tutar;
                System.out.print( "Yeni bakiyeniz: " + bakiye);
                
            }else {
                System.out.println("Yanlis secim.!");
                
            }
            
        }
        
             
    }
        
}
