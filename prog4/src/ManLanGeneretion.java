import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class ManLanGeneretion {

    static ArrayList<String> programKomutlari = new ArrayList<>();
    static ArrayList<String> gorunenSatirlar = new ArrayList<>();
    static Map<String, Integer> etiketTablosu = new HashMap<>();

    static final Map<String, String> op5Map = new HashMap<>();
    static final Map<String, String> reg3Map = new HashMap<>();

    static final Set<String> dallanmaKomutlari = new HashSet<>();
    static final Set<String> tekOperandKomutlari = new HashSet<>();

    static {
        op5Map.put("ATM", "00000");
        op5Map.put("TOP", "00001");
        op5Map.put("CRP", "00010");
        op5Map.put("CIK", "00011");
        op5Map.put("BOL", "00100");
        op5Map.put("VE", "00101");
        op5Map.put("VEY", "00110");
        op5Map.put("D", "00111");
        op5Map.put("DEG", "01000");
        op5Map.put("DE", "01001");
        op5Map.put("DED", "01010");
        op5Map.put("DB", "01011");
        op5Map.put("DBE", "01100");
        op5Map.put("DK", "01101");
        op5Map.put("DKE", "01110");
        op5Map.put("OKU", "01111");
        op5Map.put("YAZ", "10000");

        reg3Map.put("AX", "000");
        reg3Map.put("BX", "001");
        reg3Map.put("CX", "010");
        reg3Map.put("DX", "011");

        dallanmaKomutlari.add("D");
        dallanmaKomutlari.add("DE");
        dallanmaKomutlari.add("DED");
        dallanmaKomutlari.add("DB");
        dallanmaKomutlari.add("DBE");
        dallanmaKomutlari.add("DK");
        dallanmaKomutlari.add("DKE");

        tekOperandKomutlari.add("OKU");
        tekOperandKomutlari.add("YAZ");
        tekOperandKomutlari.add("DEG");
    }

    static void dosyayiOkuVeEtiketleriTopla(String yol) throws Exception {
        programKomutlari.clear();
        gorunenSatirlar.clear();
        etiketTablosu.clear();

        try (BufferedReader br = new BufferedReader(new FileReader(yol))) {
            String satir;
            while ((satir = br.readLine()) != null) {
                String temizSatir = satirTemizle(satir);
                if (temizSatir.length() == 0) {
                    continue;
                }
                if (temizSatir.equals("SON")) {
                    break;
                }

                int ikiNokta = temizSatir.indexOf(':');
                if (ikiNokta != -1) {
                    String etiket = temizSatir.substring(0, ikiNokta).trim();
                    if (etiket.length() > 0) {
                        etiketEkle(etiket, programKomutlari.size());
                    }
                    String kalan = temizSatir.substring(ikiNokta + 1).trim();
                    if (kalan.length() > 0) {
                        if (kalan.equals("SON")) {
                            break;
                        }
                        programKomutlari.add(kalan);
                        gorunenSatirlar.add(etiket + ": " + kalan);
                    }
                } else {
                    programKomutlari.add(temizSatir);
                    gorunenSatirlar.add(temizSatir);
                }
            }
        }
    }

    static String satirTemizle(String metin) {
        int noktalivirgulIndex = metin.indexOf(';');
        int kareIndex = metin.indexOf('#');
        int kesilecekIndex = -1;
        if (noktalivirgulIndex != -1 && kareIndex != -1) {
            kesilecekIndex = Math.min(noktalivirgulIndex, kareIndex);
        } else if (noktalivirgulIndex != -1) {
            kesilecekIndex = noktalivirgulIndex;
        } else if (kareIndex != -1) {
            kesilecekIndex = kareIndex;
        }
        if (kesilecekIndex != -1) {
            metin = metin.substring(0, kesilecekIndex);
        }
        return metin.trim();
    }

    static void etiketEkle(String etiketAdi, int adres) {
        if (!etiketTablosu.containsKey(etiketAdi)) {
            etiketTablosu.put(etiketAdi, adres);
        }
    }

    static int etiketBulAdres(String etiketAdi) {
        Integer adresDegeri = etiketTablosu.get(etiketAdi);
        return (adresDegeri == null) ? -1 : adresDegeri;
    }

    static String cevirVeYazdir() {
        StringBuilder hexToplam = new StringBuilder();
        for (int komutIndexi = 0; komutIndexi < programKomutlari.size(); komutIndexi++) {
            String satir = programKomutlari.get(komutIndexi);
            String gorunenSatir = gorunenSatirlar.get(komutIndexi);
            String[] tokenlar = tokenAyir(satir);
            if (tokenlar.length == 0) {
                continue;
            }
            String komut = tokenlar[0];
            if (komut.equals("SON")) {
                break;
            }
            String op5 = komutKodu5(komut);
            if (op5 == null) {
                continue;
            }

            String hex = null;
            if (branchMi(komut)) {
                hex = encodeBranch(komutIndexi, op5, tokenlar, gorunenSatir);
            } else if (tekOperandMi(komut)) {
                hex = encodeTekOperand(op5, tokenlar, gorunenSatir);
            } else {
                hex = encodeIkiOperand(op5, tokenlar, gorunenSatir);
            }
            if (hex != null) {
                hexToplam.append(hex);
            }
        }
        return hexToplam.toString();
    }

    static String encodeBranch(int satirIndexi, String op5, String[] tokenlar, String gorunenSatir) {
        if (tokenlar.length != 2) {
            return null;
        }
        int etiketAdresi = etiketBulAdres(tokenlar[1]);

        int offset = (etiketAdresi == -1) ? 0 : etiketAdresi - satirIndexi;
        int offset7 = (offset < 0) ? (1 << 7) + offset : offset;

        String bitDizisi = op5 + ikilikNbit(offset7, 7);
        String hex = bitsToHex(bitDizisi);
        System.out.println(gorunenSatir + " -> " + bitDizisi + " -> " + dordluGrupla(bitDizisi) + " -> " + hex);
        return hex;
    }

    static String encodeTekOperand(String op5, String[] tokenlar, String gorunenSatir) {
        if (tokenlar.length != 2) {
            return null;
        }
        String reg3 = regKodu3(tokenlar[1]);
        if (reg3 == null) {
            return null;
        }
        String bitDizisi = op5 + reg3; 
        String hex = bitsToHex(bitDizisi);
        System.out.println(gorunenSatir + " -> " + bitDizisi + " -> " + dordluGrupla(bitDizisi) + " -> " + hex);
        return hex;
    }

    static String encodeIkiOperand(String op5, String[] tokenlar, String gorunenSatir) {
        if (tokenlar.length != 3) {
            return null;
        }
        String hedefReg3 = regKodu3(tokenlar[1]);
        if (hedefReg3 == null) {
            return null;
        }
        String ikinciOp = tokenlar[2];
        String kaynak4bit;
        String kaynakReg3 = regKodu3(ikinciOp);
        if (kaynakReg3 != null) {
            kaynak4bit = "0" + kaynakReg3;
        } else {
            int sayi = sayiOku(ikinciOp);
            if (sayi < 0 || sayi > 15) {
                return null;
            }
            kaynak4bit = ikilikNbit(sayi, 4);
        }
        String bitDizisi = op5 + hedefReg3 + kaynak4bit;
        String hex = bitsToHex(bitDizisi);
        System.out.println(gorunenSatir + " -> " + bitDizisi + " -> " + dordluGrupla(bitDizisi) + " -> " + hex);
        return hex;
    }

    static String komutKodu5(String komut) {
        return op5Map.get(komut);
    }

    static String regKodu3(String reg) {
        return reg3Map.get(reg);
    }

    static boolean branchMi(String komut) {
        return dallanmaKomutlari.contains(komut);
    }

    static boolean tekOperandMi(String komut) {
        return tekOperandKomutlari.contains(komut);
    }

    static String[] tokenAyir(String metin) {
        metin = metin.replace(',', ' ').trim();
        ArrayList<String> tokenListesi = new ArrayList<>();
        int idx = 0;
        while (idx < metin.length()) {
            while (idx < metin.length() && metin.charAt(idx) == ' ') {
                idx++;
            }
            if (idx >= metin.length()) {
                break;
            }
            int basIndex = idx;
            while (idx < metin.length() && metin.charAt(idx) != ' ') {
                idx++;
            }
            String token = metin.substring(basIndex, idx).trim();
            if (token.length() > 0) {
                tokenListesi.add(token);
            }
        }
        String[] tokenlar = new String[tokenListesi.size()];
        for (int j = 0; j < tokenListesi.size(); j++) {
            tokenlar[j] = tokenListesi.get(j);
        }
        return tokenlar;
    }

    static int sayiOku(String metin) {
        int deger = 0;
        for (int idx = 0; idx < metin.length(); idx++) {
            char karakter = metin.charAt(idx);
            if (karakter < '0' || karakter > '9') {
                return -1;
            }
            deger = deger * 10 + (karakter - '0');
        }
        return deger;
    }

    static String ikilikNbit(int deger, int bit) {
        StringBuilder sb = new StringBuilder();
        for (int pos = bit - 1; pos >= 0; pos--) {
            int bitDegeri = (deger >> pos) & 1;
            sb.append(bitDegeri == 1 ? '1' : '0');
        }
        return sb.toString();
    }

    static String dordluGrupla(String bitDizisi) {
        StringBuilder out = new StringBuilder();
        for (int idx = 0; idx < bitDizisi.length(); idx++) {
            out.append(bitDizisi.charAt(idx));
            if ((idx % 4) == 3 && idx != bitDizisi.length() - 1) {
                out.append(' ');
            }
        }
        return out.toString();
    }

    static String bitsToHex(String bitDizisi) {
        int dolgu = (4 - (bitDizisi.length() % 4)) % 4;
        StringBuilder tamBitDizisi = new StringBuilder();
        for (int i = 0; i < dolgu; i++) {
            tamBitDizisi.append('0');
        }
        tamBitDizisi.append(bitDizisi);
        StringBuilder hexCikti = new StringBuilder();
        for (int idx = 0; idx < tamBitDizisi.length(); idx += 4) {
            int deger = 0;
            for (int j = 0; j < 4; j++) {
                deger = deger * 2 + (tamBitDizisi.charAt(idx + j) == '1' ? 1 : 0);
            }
            hexCikti.append(hexKarakter(deger));
        }
        return hexCikti.toString();
    }

    static char hexKarakter(int deger) {
        if (deger < 10) {
            return (char) ('0' + deger);
        }
        return (char) ('A' + (deger - 10));
    }

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.print("Dosya yolunu gir: ");
        String yol = sc.nextLine().trim();
        dosyayiOkuVeEtiketleriTopla(yol);
        String tumHex = cevirVeYazdir();
        System.out.println("----------------------------------");
        System.out.println(tumHex);
    }
}

