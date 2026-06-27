import java.util.Scanner;

//veriyapilari24@gmail.com
//02210224024
public class HastaneKuyrugu {

    public static void main(String[] args) {
        
        String[] hastaKuyrugu = new String[10];
        int bas =0; 
        int son = 0; 

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("1- Hasta ekle");
            System.out.println("2- Hasta cikar");
            System.out.println("3- Kuyruktaki hastalari goster");
            System.out.println("4- Cikiss");
            System.out.print("Secimi yapin\n ");
            int secim = scanner.nextInt();
            scanner.nextLine(); 

            switch (secim) {
                case 1:               
                    if (son < hastaKuyrugu.length) {
                        System.out.print("Hasta ismi gir:");
                       String hasta = scanner.nextLine();
                        hastaKuyrugu[son] = hasta; 
                          son++; 
                        System.out.println("Hasta eklendi: \n" + hasta);
                    } else {
                        System.out.println("Kuyruk dolu, daha fazla hasta ekleyemezsiniz.");
                    }
                    break;

                case 2:
                   
               if (bas < son) {
                        System.out.println("Hasta cikarildiı: " + hastaKuyrugu[bas] + "\n");
                         hastaKuyrugu[bas] = null; 
                         bas++; 
                 } else{
                        System.out.println("uyruk bos!");
                 }
               
                         break ;

                case 3:
                   
                  System.out.println("Hasta Listesi:");
                  if (bas < son) {
                        for (int i = bas; i < son; i++) {
                           
                           System.out.println((i + 1) + ". Hasta: " + hastaKuyrugu[i]);
                        }
                   } else {
                        System.out.println("Kuyrukta hasta yok.");
                    }
                  
                      break ;

                case 4:
                    System.out.println("Cikis yapiliyor");
                    
                     scanner.close();                     
                    return; 

                default:                 
                    System.out.println("Gecersiz secim. 1-4 arası girin.");
                    
                     break;
            }
        }
    }
}
