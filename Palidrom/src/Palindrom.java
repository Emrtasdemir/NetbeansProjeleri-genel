
import java.util.Scanner;


public class Palindrom {
         public static boolean palindrom( String dizi,int bas,int son) {
        
        if (bas >=son) {
            return true; 
        }
        if (dizi.charAt(bas) != dizi.charAt(son)) {
            return false;
        }
           return palindrom( dizi , bas + 1 , son - 1 );
    }
         
         
      public static void main(String[] args) {
          Scanner scanner = new Scanner(System.in);

          System.out.print("kelime gir: ");
          String kelime = scanner.nextLine();
            
          if(palindrom( kelime,  0, kelime.length() - 1)){
             System.out.println("palindromdur");
          }  else{
            System.out.println("palindrom degildir.");                  
        }                
             scanner.close();
        }
    }  
                
    

