import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Lütfen dosya ismini giriniz: ");
        String dosyaAdi = input.nextLine();

        try {
            File dosya = new File(dosyaAdi);
            try (Scanner dosyaOkuyucu = new Scanner(dosya)) {
                while (dosyaOkuyucu.hasNextLine()) {
                    String satir = dosyaOkuyucu.nextLine();
                    
                    for (int i = 0; i < satir.length(); i++) {
                        char karakter = satir.charAt(i);
                        int asciiDegeri = (int) karakter;
                        
                        if (asciiDegeri == 43 || asciiDegeri == 45 || asciiDegeri == 42 || asciiDegeri == 47 || asciiDegeri == 40 || asciiDegeri == 41) {
                            System.out.print(" " + karakter + " ");
                        } else if (asciiDegeri >= 48 && asciiDegeri <= 57) {
                            System.out.print(karakter);
                        }
                    }
                    System.out.println();
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Dosya bulunamadı: " + dosyaAdi);
        }
    }
}