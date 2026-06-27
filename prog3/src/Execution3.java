import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Execution3 {

    static final int RAM_BOYUTU = 256;

    static int AX, BX, CX, DX;
    static int[] RAM = new int[RAM_BOYUTU];

    static boolean SifirBayrak;
    static boolean IsaretBayrak;
    static boolean TasmaBayrak;

    static ArrayList<String[]> komutListesi = new ArrayList<>();
    static Map<String, Integer> etiketAdresleri = new HashMap<>();

    static Scanner giris = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.print("Calistirilacak dosyanin adi: ");
        String dosyaAdi = giris.nextLine();
        try {
            dosyayiHafizayaYukle(dosyaAdi);
            islemciyiBaslat();
        } catch (Exception e) {
            System.out.println("Hata: Program calisirken bir sorun olustu.");
        }
    }

    static void dosyayiHafizayaYukle(String dosyaAdi) throws Exception {
        BufferedReader okuyucu = new BufferedReader(new FileReader(dosyaAdi));
        String satirMetni;

        while ((satirMetni = okuyucu.readLine()) != null) {
            int yorumKonumu = satirMetni.indexOf(';');
            if (yorumKonumu >= 0) {
                satirMetni = satirMetni.substring(0, yorumKonumu);
            }

            satirMetni = satirMetni.trim();
            if (satirMetni.length() == 0) {
                continue;
            }

            String[] tokenler = satirMetni.split("\\s+");

            if (tokenler[0].endsWith(":")) {
                String etiketAdi = tokenler[0].substring(0, tokenler[0].length() - 1);
                etiketAdresleri.put(etiketAdi, komutListesi.size());

                if (tokenler.length > 1) {
                    String[] komutParcalari = new String[tokenler.length - 1];
                    for (int i = 1; i < tokenler.length; i++) {
                        komutParcalari[i - 1] = tokenler[i];
                    }
                    komutListesi.add(komutParcalari);
                }
            } else {
                komutListesi.add(tokenler);
            }
        }

        okuyucu.close();
    }

    static void islemciyiBaslat() {
        int komutIndex = 0;

        while (komutIndex >= 0 && komutIndex < komutListesi.size()) {
            String[] komutSatiri = komutListesi.get(komutIndex);
            String komut = komutSatiri[0];

            int nextIndex = komutIndex + 1;

            if (komut.equals("SON")) {
                break;
            }

            if (komut.equals("ATM")) {
                komutATM(komutSatiri[1], komutSatiri[2]);
            } else if (komut.equals("TOP")) {
                komutTOP(komutSatiri[1], komutSatiri[2]);
            } else if (komut.equals("CIK")) {
                komutCIK(komutSatiri[1], komutSatiri[2]);
            } else if (komut.equals("CRP")) {
                komutCRP(komutSatiri[1], komutSatiri[2]);
            } else if (komut.equals("BOL")) {
                komutBOL(komutSatiri[1], komutSatiri[2]);
            } else if (komut.equals("VE")) {
                komutVE(komutSatiri[1], komutSatiri[2]);
            } else if (komut.equals("VEY")) {
                komutVEY(komutSatiri[1], komutSatiri[2]);
            } else if (komut.equals("DEG")) {
                komutDEG(komutSatiri[1]);
            } else if (komut.equals("OKU")) {
                komutOKU(komutSatiri[1]);
            } else if (komut.equals("YAZ")) {
                komutYAZ(komutSatiri[1]);
            } else if (komut.equals("D")) {
                nextIndex = etiketeGit(komutSatiri[1]);
            } else if (komut.equals("DE")) {
                if (SifirBayrak) {
                    nextIndex = etiketeGit(komutSatiri[1]);
                }
            } else if (komut.equals("DED")) {
                if (!SifirBayrak) {
                    nextIndex = etiketeGit(komutSatiri[1]);
                }
            } else if (komut.equals("DB")) {
                if (!IsaretBayrak && !SifirBayrak) {
                    nextIndex = etiketeGit(komutSatiri[1]);
                }
            } else if (komut.equals("DBE")) {
                if (!IsaretBayrak || SifirBayrak) {
                    nextIndex = etiketeGit(komutSatiri[1]);
                }
            } else if (komut.equals("DK")) {
                if (IsaretBayrak && !SifirBayrak) {
                    nextIndex = etiketeGit(komutSatiri[1]);
                }
            } else if (komut.equals("DKE")) {
                if (IsaretBayrak || SifirBayrak) {
                    nextIndex = etiketeGit(komutSatiri[1]);
                }
            } else {
                System.out.println("HATA: Tanimsiz komut: " + komut);
                break;
            }

            if (nextIndex < 0) {
                break;
            }

            komutIndex = nextIndex;
        }

        System.out.println("\nPROGRAM SONU");
        System.out.println("Register Degerleri:");
        System.out.println("AX: " + AX);
        System.out.println("BX: " + BX);
        System.out.println("CX: " + CX);
        System.out.println("DX: " + DX);

        System.out.println("\nBayraklar:");
        System.out.println("SifirBayrak (Zero): " + SifirBayrak);
        System.out.println("IsaretBayrak (Sign): " + IsaretBayrak);
        System.out.println("TasmaBayrak (Overflow): " + TasmaBayrak);
    }

    static void komutATM(String hedef, String kaynak) {
        int deger = operandDegeri(kaynak);
        if (adresMi(hedef)) {
            int adres = adresiCoz(hedef);
            RAM[adres] = byteDonustur(deger);
        } else {
            int sonuc8Bit = byteDonustur(deger);
            registeraYaz(hedef, sonuc8Bit);
            bayraklariGuncelle(deger, sonuc8Bit);
        }
    }

    static void komutTOP(String reg, String op) {
        int a = registerOku(reg);
        int b = operandDegeri(op);
        int gercekSonuc = a + b;
        int sonuc8Bit = byteDonustur(gercekSonuc);
        registeraYaz(reg, sonuc8Bit);
        bayraklariGuncelle(gercekSonuc, sonuc8Bit);
    }

    static void komutCIK(String reg, String op) {
        int a = registerOku(reg);
        int b = operandDegeri(op);
        int gercekSonuc = a - b;
        int sonuc8Bit = byteDonustur(gercekSonuc);
        registeraYaz(reg, sonuc8Bit);
        bayraklariGuncelle(gercekSonuc, sonuc8Bit);
    }

    static void komutCRP(String reg, String op) {
        int a = registerOku(reg);
        int b = operandDegeri(op);
        int gercekSonuc = a * b;
        int sonuc8Bit = byteDonustur(gercekSonuc);
        registeraYaz(reg, sonuc8Bit);
        bayraklariGuncelle(gercekSonuc, sonuc8Bit);
    }

    static void komutBOL(String reg, String op) {
        int a = registerOku(reg);
        int b = operandDegeri(op);
        if (b == 0) {
            System.out.println("HATA: Sifira bolme hatasi");
            return;
        }
        int gercekSonuc = a / b;
        int sonuc8Bit = byteDonustur(gercekSonuc);
        registeraYaz(reg, sonuc8Bit);
        bayraklariGuncelle(gercekSonuc, sonuc8Bit);
    }

    static void komutVE(String reg, String op) {
        int a = registerOku(reg) & 255;
        int b = operandDegeri(op) & 255;
        int sonuc = a & b;
        int sonuc8Bit = byteDonustur(sonuc);
        registeraYaz(reg, sonuc8Bit);
        bayraklariGuncelle(sonuc8Bit, sonuc8Bit);
        TasmaBayrak = false;
    }

    static void komutVEY(String reg, String op) {
        int a = registerOku(reg) & 255;
        int b = operandDegeri(op) & 255;
        int sonuc = a | b;
        int sonuc8Bit = byteDonustur(sonuc);
        registeraYaz(reg, sonuc8Bit);
        bayraklariGuncelle(sonuc8Bit, sonuc8Bit);
        TasmaBayrak = false;
    }

    static void komutDEG(String reg) {
        int a = registerOku(reg) & 255;
        int sonuc = (~a) & 255;
        int sonuc8Bit = byteDonustur(sonuc);
        registeraYaz(reg, sonuc8Bit);
        bayraklariGuncelle(sonuc8Bit, sonuc8Bit);
        TasmaBayrak = false;
    }

    static void komutOKU(String reg) {
        System.out.print("Deger Gir (" + reg + "): ");
        try {
            int girilen = giris.nextInt();
            giris.nextLine();
            int sonuc8Bit = byteDonustur(girilen);
            registeraYaz(reg, sonuc8Bit);
            bayraklariGuncelle(girilen, sonuc8Bit);
        } catch (Exception e) {
            System.out.println("Hata: Gecersiz sayi.");
            giris.nextLine();
        }
    }

    static void komutYAZ(String op) {
        int deger = operandDegeri(op);
        System.out.println("> " + deger);
    }

    static int operandDegeri(String token) {
        if (adresMi(token)) {
            int adres = adresiCoz(token);
            return RAM[adres];
        }
        if (registerMi(token)) return registerOku(token);
        return Integer.parseInt(token);
    }

    static int adresiCoz(String token) {
        String icerik = token.substring(1, token.length() - 1);
        int adres;
        if (registerMi(icerik)) adres = registerOku(icerik);
        else adres = Integer.parseInt(icerik);
        return adres & 255;
    }

    static int etiketeGit(String etiketAdi) {
        Integer hedef = etiketAdresleri.get(etiketAdi);
        if (hedef == null) {
            System.out.println("HATA: Etiket bulunamadi: " + etiketAdi);
            return -1;
        }
        return hedef;
    }

    static boolean adresMi(String s) {
        return s.startsWith("[") && s.endsWith("]");
    }

    static boolean registerMi(String s) {
        return s.equals("AX") || s.equals("BX") || s.equals("CX") || s.equals("DX");
    }

    static int registerOku(String regAd) {
        switch (regAd) {
            case "AX": return AX;
            case "BX": return BX;
            case "CX": return CX;
            case "DX": return DX;
            default: return 0;
        }
    }

    static void registeraYaz(String regAd, int deger) {
        switch (regAd) {
            case "AX": AX = deger; break;
            case "BX": BX = deger; break;
            case "CX": CX = deger; break;
            case "DX": DX = deger; break;
        }
    }

    static int byteDonustur(int deger) {
        int x = deger & 255;
        if (x >= 128) x -= 256;
        return x;
    }

    static void bayraklariGuncelle(int gercekSonuc, int sonuc8Bit) {
        SifirBayrak = (sonuc8Bit == 0);
        IsaretBayrak = (sonuc8Bit < 0);
        TasmaBayrak = (gercekSonuc < -128 || gercekSonuc > 127);
    }
}