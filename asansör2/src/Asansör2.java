import java.util.Scanner;

class Asansör2 {
    private int mevcutKat;
    private final int maksimumKat;
    private final int kapasite;
    private int mevcutYuk;

    public Asansör2int maksimumKat, int kapasite) {
        this.maksimumKat = maksimumKat;
        this.kapasite = kapasite;
        this.mevcutKat = 1;  // Asansör başlangıç katı
        this.mevcutYuk = 0;
    }

    public int getMevcutKat() {
        return mevcutKat;
    }

    public int getMaksimumKat() {
        return maksimumKat;
    }

    public int getKapasite() {
        return kapasite;
    }

    public int getMevcutYuk() {
        return mevcutYuk;
    }

    public void yukariGit(int hedefKat) {
        if (hedefKat <= maksimumKat && hedefKat > mevcutKat) {
            hareketEt(hedefKat);
        } else {
            System.out.println("Geçerli bir hedef kat seçiniz.");
        }
    }

    public void asagiGit(int hedefKat) {
        if (hedefKat >= 1 && hedefKat < mevcutKat) {
            hareketEt(hedefKat);
        } else {
            System.out.println("Geçerli bir hedef kat seçiniz.");
        }
    }

    private void hareketEt(int hedefKat) {
        System.out.println("Asansör " + (hedefKat > mevcutKat ? "yukarı" : "aşağı") + " hareket ediyor...");
        mevcutKat = hedefKat;
        System.out.println("Asansör " + mevcutKat + ". kata ulaştı.");
    }

    public void kisiEkle(int agirlik) {
        if (mevcutYuk + agirlik <= kapasite) {
            mevcutYuk += agirlik;
        } else {
            System.out.println("Asansör kapasitesi aşıldı. Bu kadar kişi alamaz.");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Asansörün hizmet vereceği kat sayısını giriniz: ");
        int maksimumKat = scanner.nextInt();

        System.out.print("Asansörün kapasitesini giriniz: ");
        int kapasite = scanner.nextInt();

        Asansor asansor = new Asansor(maksimumKat, kapasite);

        while (true) {
            System.out.println("\n----- MENÜ -----");
            System.out.println("1. Yukarı Git");
            System.out.println("2. Aşağı Git");
            System.out.println("3. Asansör Bilgileri");
            System.out.println("4. Çıkış");
            System.out.print("Seçiminizi yapınız: ");

            int secim = scanner.nextInt();

            switch (secim) {
                case 1:
                    System.out.print("Hedef katı giriniz: ");
                    int yukariHedef = scanner.nextInt();
                    asansor.yukariGit(yukariHedef);
                    break;
                case 2:
                    System.out.print("Hedef katı giriniz: ");
                    int asagiHedef = scanner.nextInt();
                    asansor.asagiGit(asagiHedef);
                    break;
                case 3:
                    System.out.println("\nAsansör Bilgileri:");
                    System.out.println("Şu anki kat: " + asansor.getMevcutKat());
                    System.out.println("Maksimum kat: " + asansor.getMaksimumKat());
                    System.out.println("Kapasite: " + asansor.getKapasite());
                    System.out.println("Şu anki yük: " + asansor.getMevcutYuk());
                    break;
                case 4:
                    System.out.println("Çıkış yapılıyor...");
                    System.exit(0);
                default:
                    System.out.println("Geçersiz seçim! Tekrar deneyin.");
            }
        }
    }
}
