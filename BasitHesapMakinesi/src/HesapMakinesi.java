

import java.util.Scanner;


public class HesapMakinesi {
    public static void main(String[] args) {
        System.setProperty("file.encoding", "UTF-8");

        Scanner scanner = new Scanner(System.in);
        
        System.out.print("1.sayiyi girin:");
        double sayi1 = scanner.nextDouble();
        
        System.out.print("2.sayiyi girin:");
        double sayi2 = scanner.nextDouble();
        
        System.out.println("Islem Secin: \n1-Toplama \n2-Cikarma \n3-Carpma \n4-Bolme");
        int islem = scanner.nextInt();
        
        double sonuc = 0;
        
        switch (islem) {
            case 1:
                System.out.println("Sonuc:" + (sayi1 + sayi2));
                break;
            case 2:
                System.out.println("Sonuc: " + (sayi1 - sayi2));
                break;
            case 3:
                System.out.println("Sonuc: " + (sayi1 * sayi2));
                break;    
            case 4:
                if(sayi2 != 0){
                    System.out.println("Sonuc: " + (sayi1 / sayi2));
                }else{
                    System.out.println("Hatalı islem 0'a bolunemez.!");  
                }
                break;
            default:
                System.out.println("GeÇersiz secim");
                break;
        
    }
}
}