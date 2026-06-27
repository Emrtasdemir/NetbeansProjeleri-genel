
import java.util.Scanner;
import javax.swing.filechooser.FileSystemView;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Calisanlar Progamina Hosgeldiniz..");

        String islemler = "Islemler..\n"
                + "1.Yazilimci Islemleri\n"
                + "2.Yönetici Islemleri\n"
                + "Cikis icin q'ya basiniz";
        System.out.println("***************************");
        System.out.println(islemler);
        System.out.println("****************************");

        while (true) {
            System.out.print("Islem Seciniz:");
            String islem = scanner.nextLine();

            if (islem.equals("q")) {
                System.out.println("Programdan cikiliyor.");
                break;
            } else if (islem.equals("1")) {
                Yazilimci yazilimci = new Yazilimci("Emir", "Tasdemir", 557, "Python, Java");
                String yazilimci_islem = "1.Format at\n"
                        + "2.Bilgileri Göster\n"
                        + "Cikis icin q'ya basin.";
                System.out.println(yazilimci_islem);
                while (true) {
                    System.out.print("Islem Seciniz:");
                    String y_islem = scanner.nextLine();

                    if (y_islem.equals("q")) {
                        System.out.println("Yazilimci Işlemlerşnden Cikiliyor");
                        break;
                    } else if (y_islem.equals("1")) {
                        System.out.println("Isletim Sistemi:");
                        String isletim_sistemi = scanner.nextLine();
                        yazilimci.formatAt(isletim_sistemi);

                    } else if (y_islem.equals("2")) {
                        yazilimci.bilgiGöster();

                    } else {
                        System.out.println("Gecersiz Yazilimci Islemi...");
                    }
                }
            } else if (islem.equals("2")) {
                Yönetici yönetici = new Yönetici("Nujinda", "Kise", 558, 3);

                String yönetici_islem = "Yönetici Islemleri\n"
                        + "1.Zam Yap\n"
                        + "2.Bilgileri Göster\n"
                        + "Cikis icin q basin..";
                System.out.println(yönetici_islem);

                while (true) {
                    System.out.print("Islem Seciniz:");
                    String y_islem = scanner.nextLine();

                    if (y_islem.equals("q")) {
                        System.out.println("Yönetici Islemlerinden Cikiliyor");
                        break;

                    } else if (y_islem.equals("1")) {
                        System.out.println("Yöneticinin ne kadar zam yapmasini istiyorsunuz:");
                        int zamMiktari = scanner.nextInt();
                        scanner.nextLine();
                        yönetici.zamYap(zamMiktari);

                    } else if (y_islem.equals("2")) {
                        yönetici.bilgiGöster();

                    } else {
                        System.out.println("Gecersiz Yönetici Islemi...");
                    }

                }
            } else {
                System.out.println("Gecersiz Islem...");
            }
        }
    }

}
