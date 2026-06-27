
import java.util.Scanner;


public class Giris {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int hak = 3;
        String kullanici_adi = "emrtasdemir";
        String kullanici_parola= "Tatvan.13";
 
        System.out.println("**********************");
        System.out.println("Kullanici giris ekrani");
        System.out.println("**********************");
        System.out.println("            ");
        while(true){
            System.out.print("Kullanici adi gir:");
            String kullanici = scanner.nextLine();
            
            System.out.print("Parola gir:");
            String parola = scanner.nextLine();
            
            if (kullanici.equals(kullanici_adi  )&& parola.equals(kullanici_parola)) {
                System.out.println("Hosgeldiniz. " + kullanici );
                break;
               } else if(kullanici.equals(kullanici_adi) && !parola.equals(kullanici_parola)){
                        System.out.println("Parola hatali..");    
                        hak -= 1;
               
               } else if(!kullanici.equals(kullanici_adi) && parola.equals(kullanici_parola)){
                        System.out.println("Kullanici adi hatali..");
                        hak -= 1;
               }else{
                   System.out.println("Kullanici adi ve parola hatali....");
                        hak -= 1;
            
            
        }
        
            if(hak == 0){
                System.out.println("Giris hakkiniz bitti. Tekrar bekleriz.");
            }
        }
        scanner.close();
        
    }
    
}
