import java.util.Scanner;

public class gramer {

    public static boolean metinKarsilastir(String metin1, String metin2) {
        return metin1.toLowerCase().equals(metin2.toLowerCase());
    }

    public static boolean ozneMi(String kelime) {
        String[] ozneler = {
                "Ben", "Sen", "Hasan", "Nergis", "Nurşah", "Elif",
                "Abdulrezzak", "Şehribanu", "Zeynelabidin", "Naki", "Furkan"
        };

        for (int i = 0; i < ozneler.length; i++) {
            if (metinKarsilastir(kelime, ozneler[i])) {
                return true;
            }
        }

        return false;
    }

    public static boolean nesneMi(String kelime) {
        String[] nesneler = {
                "Bahçe", "Okul", "Park", "Sınıf", "Yarın", "Pazartesi", "Salı",
                "Çarşamba", "Perşembe", "Cuma", "Cumartesi", "Pazar",
                "Merkez", "Ev", "Kitap", "Defter", "Güneş", "Beydağı", "Kantin"
        };

        for (int i = 0; i < nesneler.length; i++) {
            if (metinKarsilastir(kelime, nesneler[i])) {
                return true;
            }
        }

        return false;
    }

    public static boolean yuklemMi(String kelime) {
        String[] yuklemler = {
                "Gitmek", "Gelmek", "Okumak", "Yazmak", "Yürümek", "Görmek"
        };

        for (int i = 0; i < yuklemler.length; i++) {
            if (metinKarsilastir(kelime, yuklemler[i])) {
                return true;
            }
        }

        return false;
    }

    public static boolean noktaMi(String kelime) {
        return kelime.equals(".");
    }

    public static boolean harfMi(char karakter) {
        if (karakter >= 'a' && karakter <= 'z') return true;
        if (karakter >= 'A' && karakter <= 'Z') return true;

        if (karakter == 'ç' || karakter == 'Ç') return true;
        if (karakter == 'ğ' || karakter == 'Ğ') return true;
        if (karakter == 'ı' || karakter == 'I') return true;
        if (karakter == 'i' || karakter == 'İ') return true;
        if (karakter == 'ö' || karakter == 'Ö') return true;
        if (karakter == 'ş' || karakter == 'Ş') return true;
        if (karakter == 'ü' || karakter == 'Ü') return true;

        return false;
    }

    public static boolean kelimeTemizMi(String kelime) {
        if (kelime.length() == 0) {
            return false;
        }

        for (int i = 0; i < kelime.length(); i++) {
            char karakter = kelime.charAt(i);

            if (!harfMi(karakter)) {
                return false;
            }
        }

        return true;
    }

    public static String[] kelimeleriAyir(String metin) {
        String[] gecici = new String[1000];
        int sayi = 0;
        String kelime = "";

        for (int i = 0; i < metin.length(); i++) {
            char karakter = metin.charAt(i);

            if (karakter != ' ' && karakter != '\n' && karakter != '\t' && karakter != '\r') {
                kelime = kelime + karakter;
            } else {
                if (kelime.length() > 0) {
                    gecici[sayi] = kelime;
                    sayi++;
                    kelime = "";
                }
            }
        }

        if (kelime.length() > 0) {
            gecici[sayi] = kelime;
            sayi++;
        }

        String[] kelimeler = new String[sayi];
        for (int i = 0; i < sayi; i++) {
            kelimeler[i] = gecici[i];
        }

        return kelimeler;
    }

    public static boolean kontrolEt(String metin) {
        String[] kelimeler = kelimeleriAyir(metin);

        if (kelimeler.length == 0) {
            return false;
        }

        if (kelimeler.length % 4 != 0) {
            return false;
        }

        for (int i = 0; i < kelimeler.length; i = i + 4) {
            if (!kelimeTemizMi(kelimeler[i])) {
                return false;
            }

            if (!kelimeTemizMi(kelimeler[i + 1])) {
                return false;
            }

            if (!kelimeTemizMi(kelimeler[i + 2])) {
                return false;
            }

            if (!ozneMi(kelimeler[i])) {
                return false;
            }

            if (!nesneMi(kelimeler[i + 1])) {
                return false;
            }

            if (!yuklemMi(kelimeler[i + 2])) {
                return false;
            }

            if (!noktaMi(kelimeler[i + 3])) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, "UTF-8");

        System.out.println("Metin giriniz:");
        System.out.println("Noktadan once ve sonra bosluk birakiniz.");
        System.out.println("Bitirmek icin bos satira basin.");

        String metin = "";

        while (true) {
            String satir = scanner.nextLine();

            if (satir.length() == 0) {
                break;
            }

            metin = metin + satir + " ";
        }

        boolean sonuc = kontrolEt(metin);

        if (sonuc) {
            System.out.println("Evet . Girilen metin gramer kurallarina uygundur.");
        } else {
            System.out.println("Hayir . Girilen metin gramer kurallarina uygun degildir.");
        }

        scanner.close();
    }
}