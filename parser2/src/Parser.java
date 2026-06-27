import java.io.*;
import java.util.*;

public class Parser {
    static boolean boslukKontrolu(char karakter) {
        return karakter == ' ' || karakter == '\t' || karakter == '\r' || karakter == '\n';
    }

    static boolean rakamKontrolu(char karakter) {
        return karakter >= '0' && karakter <= '9';
    }

    static boolean metinKontrolu(String a, String b) {
        if (a == null || b == null) {
            return false;
        }
        if (a.length() != b.length()) {
            return false;
        }
        for (int i = 0; i < a.length(); i++) {
            if (a.charAt(i) != b.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    static String tokenOku(String satir, int baslangic) {
        String kelime = "";
        int i = baslangic;
        while (i < satir.length() && boslukKontrolu(satir.charAt(i))) {
            i++;
        }
        while (i < satir.length() && !boslukKontrolu(satir.charAt(i))) {
            kelime = kelime + satir.charAt(i);
            i++;
        }
        return kelime;
    }

    static int sonrakiKelime(String satir, int baslangic) {
        int i = baslangic;
        while (i < satir.length() && boslukKontrolu(satir.charAt(i))) {
            i++;
        }
        while (i < satir.length() && !boslukKontrolu(satir.charAt(i))) {
            i++;
        }
        return i;
    }

    static boolean registerKontrolu(String ifade) {
        if (metinKontrolu(ifade, "AX") || metinKontrolu(ifade, "BX")
                || metinKontrolu(ifade, "CX") || metinKontrolu(ifade, "DX")) {
            return true;
        }
        return false;
    }

    static boolean sayiAraligiKontrolu(String ifade) {
        if (ifade.length() == 0) {
            return false;
        }
        int deger = 0;
        int i = 0;
        while (i < ifade.length()) {
            char karakter = ifade.charAt(i);
            if (!rakamKontrolu(karakter)) {
                return false;
            }
            deger = deger * 10 + (karakter - '0');
            if (deger > 255) {
                return false;
            }
            i++;
        }
        return true;
    }

    static boolean bellekKontrolu(String ifade) {
        if (ifade.length() < 3) {
            return false;
        }
        if (ifade.charAt(0) != '[' || ifade.charAt(ifade.length() - 1) != ']') {
            return false;
        }
        int deger = 0;
        for (int i = 1; i < ifade.length() - 1; i++) {
            char karakter = ifade.charAt(i);
            if (!rakamKontrolu(karakter)) {
                return false;
            }
            deger = deger * 10 + (karakter - '0');
            if (deger > 255) {
                return false;
            }
        }
        return true;
    }

    static boolean operandKontrolu(String ifade) {
        if (registerKontrolu(ifade) || sayiAraligiKontrolu(ifade) || bellekKontrolu(ifade)) {
            return true;
        }
        return false;
    }

    static boolean etiketKontrolu(String ifade) {
        String[] etiketler = {
            "ETIKET1","ETIKET2","ETIKET3","ETIKET4","ETIKET5",
            "ETIKET6","ETIKET7","ETIKET8","ETIKET9","ETIKET10"
        };
        for (int i = 0; i < etiketler.length; i++) {
            if (metinKontrolu(ifade, etiketler[i])) {
                return true;
            }
        }
        return false;
    }

    static int OperandSayisiKontrolu(String komut) {
        if (metinKontrolu(komut, "TOP") || metinKontrolu(komut, "CRP") || metinKontrolu(komut, "CIK")
                || metinKontrolu(komut, "BOL") || metinKontrolu(komut, "VE") || metinKontrolu(komut, "VEY")
                || metinKontrolu(komut, "ATM")) {
            return 2;
        }
        if (metinKontrolu(komut, "DEG") || metinKontrolu(komut, "OKU") || metinKontrolu(komut, "YAZ")
                || metinKontrolu(komut, "DE") || metinKontrolu(komut, "DED") || metinKontrolu(komut, "DB")
                || metinKontrolu(komut, "DBE") || metinKontrolu(komut, "DK") || metinKontrolu(komut, "DKE")
                || metinKontrolu(komut, "D")) {
            return 1;
        }
        return -1;
    }

    static boolean dallanmaKomutuMu(String komut) {
        if (metinKontrolu(komut, "DE") || metinKontrolu(komut, "DED") || metinKontrolu(komut, "DB")
                || metinKontrolu(komut, "DBE") || metinKontrolu(komut, "DK") || metinKontrolu(komut, "DKE")
                || metinKontrolu(komut, "D")) {
            return true;
        }
        return false;
    }

    static boolean operandUyumKontrolu(String komut, String operand) {
        if (dallanmaKomutuMu(komut)) {
            return etiketKontrolu(operand);
        }
        return operandKontrolu(operand);
    }

    static void satirKontrolu(String satir, int satirNo, List<String> hatalar) {
        int index = 0;

        String ilk = tokenOku(satir, index);
        if (ilk.length() == 0) {
            return;
        }
        index = sonrakiKelime(satir, index);

        if (ilk.charAt(ilk.length() - 1) == ':') {
            String etiket = "";
            for (int k = 0; k < ilk.length() - 1; k++) {
                etiket = etiket + ilk.charAt(k);
            }
            if (!etiketKontrolu(etiket)) {
                hatalar.add("etiket hatasi");
                return;
            }
            ilk = tokenOku(satir, index);
            if (ilk.length() == 0) {
                return;
            }
            index = sonrakiKelime(satir, index);
        }

        String komut = ilk;
        int operandSayisi = OperandSayisiKontrolu(komut);
        if (operandSayisi == -1) {
            hatalar.add("gecersiz komut: " + komut);
            return;
        }

        for (int n = 0; n < operandSayisi; n++) {
            String op = tokenOku(satir, index);
            if (op.length() == 0) {
                hatalar.add("eksik operand");
                return;
            }
            if (!operandUyumKontrolu(komut, op)) {
                hatalar.add("hatali operand: " + op);
                return;
            }
            index = sonrakiKelime(satir, index);
        }

        String fazlalik = tokenOku(satir, index);
        if (fazlalik.length() > 0) {
            hatalar.add("fazla ifade");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("dosyanin adini girin: ");
        String dosyaYolu = scanner.nextLine();

        List<String> hatalar = new ArrayList<>();

        try (BufferedReader okuyucu = new BufferedReader(new FileReader(dosyaYolu))) {
            String satir;
            int satirNo = 0;
            while ((satir = okuyucu.readLine()) != null) {
                satirNo++;
                satirKontrolu(satir, satirNo, hatalar);
            }
        } catch (FileNotFoundException e) {
            System.out.println("dosya bulunamadi");
            return;
        } catch (IOException e) {
            System.out.println("okuma hatasi");
            return;
        }

        if (hatalar.isEmpty()) {
            System.out.println("!!Yazim Hatasi Bulunmamaktadir!!");
        } else {
            for (int i = 0; i < hatalar.size(); i++) {
                System.out.println(hatalar.get(i));
            }
            System.out.println("!!Yazim Hatasi Bulunmaktadir!!");
        }
    }
}




