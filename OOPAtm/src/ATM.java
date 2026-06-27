
import java.util.Scanner;

public class ATM {

    public void calis(Hesap hesap) {
        Giris giris = new Giris();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Bankamiza Hosgeldiniz.");
        System.out.println("*********************");
        System.out.println("Kullanici Girisi.");
        System.out.println("*********************");

        int giris_hakki = 3;
        while (true) {
            if (giris.giris(hesap)) {
                System.out.println("Giris Basarili.");
                break;

            } else {
                System.out.println("Giris Basarisiz.");
                giris_hakki -= 1;
                System.out.print("Kalan giris Hakki: " + giris_hakki);
            }
            if (giris_hakki == 0) {
                System.out.println("Giris Hakkiniz Kalmadi.!!");
                return;
            }
        }

        System.out.println("**********************");
        String islemler
                = "1.Bakiye Goruntule\n"
                + "2.Para Yatırma\n"
                + "3.Para Cek\n"
                + "q.Cikis";

        System.out.println(islemler);
        System.out.println("**********************");

        while (true) {
            System.out.println("Islem seciniz: ");
            String islem = scanner.nextLine();

            if (islem.equals("q")) {
                break;

            } else if (islem.equals("1")) {
                System.out.println("Bakiyeniz: " + hesap.getBakiye());
            } else if (islem.equals("2")) {
                System.out.print("Yatırmak istediginiz miktar: ");
                int miktar = scanner.nextInt();
                scanner.nextLine();
                hesap.paraYatir(miktar);
            } else if (islem.equals("3")) {
                System.out.print("Cekmek istediginiz miktar: ");
                int miktar = scanner.nextInt();
                scanner.nextLine();
                hesap.paraCek(miktar);
            } else {
                System.out.println("Gecersiz islem..!");
            }
        }
    }
}
