import java.io.*;
import java.util.Scanner;

public class KomutIslemci {

    // Kayıtçılar: AX, BX, CX, DX
    static int AX = 0, BX = 0, CX = 0, DX = 0;

    // Kayıtçının adresini döndüren fonksiyon
    public static int getKayitAdresi(String kayit) {
        switch (kayit) {
            case "AX":
                return AX;
            case "BX":
                return BX;
            case "CX":
                return CX;
            case "DX":
                return DX;
            default:
                return -1; // Geçersiz kayıtçı
        }
    }

    // Aritmetik taşma kontrolü
    public static void tasmaKontrol(int sonuc) {
        if (sonuc > 255) {
            System.out.println("Uyarı: Aritmetik taşma gerçekleşti!");
        }
    }

    // Komut işleme
    public static void komutIsle(String komut, String op1, String op2) {
        int kayit1 = getKayitAdresi(op1);
        int kayit2 = getKayitAdresi(op2);
        int sabit = 0;
        int sonuc = 0;

        // Eğer op2 bir kayıtçı değilse, sabit olarak kabul et
        if (kayit2 == -1) {
            try {
                sabit = Integer.parseInt(op2); // op2 sabit bir sayı ise tam sayıya çevir
            } catch (NumberFormatException e) {
                System.out.println("Hata: Geçersiz sabit sayı -> " + op2);
                return;
            }
        }

        if (kayit1 == -1) {
            System.out.println("Hata: Geçersiz kayıtçı -> " + op1);
            return;
        }

        // Komutları işle
        switch (komut) {
            case "TOP": // TOP (Toplama)
                sonuc = kayit1 + (kayit2 != -1 ? kayit2 : sabit);
                tasmaKontrol(sonuc);
                if (op1.equals("AX")) AX = sonuc;
                else if (op1.equals("BX")) BX = sonuc;
                else if (op1.equals("CX")) CX = sonuc;
                else if (op1.equals("DX")) DX = sonuc;
                break;
            case "CRP": // CRP (Çarpma)
                sonuc = kayit1 * (kayit2 != -1 ? kayit2 : sabit);
                tasmaKontrol(sonuc);
                if (op1.equals("AX")) AX = sonuc;
                else if (op1.equals("BX")) BX = sonuc;
                else if (op1.equals("CX")) CX = sonuc;
                else if (op1.equals("DX")) DX = sonuc;
                break;
            case "CIK": // CIK (Çıkarma)
                sonuc = kayit1 - (kayit2 != -1 ? kayit2 : sabit);
                if (op1.equals("AX")) AX = sonuc;
                else if (op1.equals("BX")) BX = sonuc;
                else if (op1.equals("CX")) CX = sonuc;
                else if (op1.equals("DX")) DX = sonuc;
                break;
            case "BOL": // BOL (Bölme)
                if ((kayit2 != -1 && kayit2 == 0) || (kayit2 == -1 && sabit == 0)) {
                    System.out.println("Hata: Sıfıra bölme hatası!");
                    return;
                }
                sonuc = kayit1 / (kayit2 != -1 ? kayit2 : sabit);
                if (op1.equals("AX")) AX = sonuc;
                else if (op1.equals("BX")) BX = sonuc;
                else if (op1.equals("CX")) CX = sonuc;
                else if (op1.equals("DX")) DX = sonuc;
                break;
            default:
                System.out.println("Hata: Geçersiz komut -> " + komut);
                break;
        }

        // Kayıtçıların durumunu yazdır
        System.out.println("AX: " + AX + ", BX: " + BX + ", CX: " + CX + ", DX: " + DX);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Lütfen komut dosyasının adını girin: ");
        String dosyaAdi = scanner.nextLine();
        File dosya = new File(dosyaAdi);

        if (!dosya.exists()) {
            System.out.println("Hata: Dosya açılamadı!");
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(dosya))) {
            String satir;
            while ((satir = br.readLine()) != null) {
                // Satırı temizle ve virgül gibi karakterleri kaldır
                satir = satir.trim();
                satir = satir.replace(',', ' ');

                String[] komutlar = satir.split("\\s+");
                if (komutlar.length == 3) {
                    komutIsle(komutlar[0], komutlar[1], komutlar[2]);
                } else {
                    System.out.println("Hata: Geçersiz komut satırı -> " + satir);
                }
            }
        } catch (IOException e) {
            System.out.println("Hata: Dosya okuma hatası!");
        }
    }
}
