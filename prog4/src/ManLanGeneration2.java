import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Scanner;

public class ManLanGeneration2 {

    static Scanner giris = new Scanner(System.in);

    public static void main(String[] args) throws Exception {
        System.out.print("Dosya yolunu gir: ");
        String yol = giris.nextLine().trim();

        ArrayList<String> satirlar = dosyayiOku(yol);
        StringBuilder tumHex = new StringBuilder();

        for (int i = 0; i < satirlar.size(); i++) {
            String ham = satirlar.get(i);

            String temiz = yorumSil(ham).trim();
            if (temiz.length() == 0) {
                continue;
            }

            String yazilacakSatir = temiz;

            String komutKismi;
            int ikiNokta = temiz.indexOf(':');
            if (ikiNokta >= 0) {
                komutKismi = temiz.substring(ikiNokta + 1).trim();
            } else {
                komutKismi = temiz.trim();
            }

            if (komutKismi.length() == 0) {
                continue;
            }

            String bit = satiriKodla(komutKismi);
            if (bit.length() == 0) {
                continue;
            }

            String gruplu = dortluGrupla(bit);
            String hex = bittenHex(bit);

            System.out.println(yazilacakSatir + " -> " + bit + " -> " + gruplu + " -> " + hex);
            tumHex.append(hex);
        }

        System.out.println("----------------------------------");
        System.out.println(tumHex.toString());
    }

    static ArrayList<String> dosyayiOku(String yol) throws Exception {
        ArrayList<String> liste = new ArrayList<>();
        BufferedReader br = new BufferedReader(new FileReader(yol));
        String s;

        while ((s = br.readLine()) != null) {
            if (s.trim().length() == 0) {
                continue;
            }
            liste.add(s);
        }

        br.close();
        return liste;
    }

    static String yorumSil(String satir) {
        int noktalivirgul = satir.indexOf(';');
        int ciftslash = satir.indexOf("//");

        int kes = -1;

        if (noktalivirgul >= 0) {
            kes = noktalivirgul;
        }

        if (ciftslash >= 0) {
            if (kes < 0) {
                kes = ciftslash;
            } else {
                kes = Math.min(kes, ciftslash);
            }
        }

        if (kes >= 0) {
            return satir.substring(0, kes);
        }

        return satir;
    }

    static String[] tokenlereAyir(String satir) {
        ArrayList<String> t = new ArrayList<>();
        StringBuilder sb = new StringBuilder();

        boolean koseIcinde = false;

        for (int i = 0; i < satir.length(); i++) {
            char c = satir.charAt(i);

            if (c == '[') {
                koseIcinde = true;

                if (sb.length() > 0) {
                    t.add(sb.toString());
                    sb.setLength(0);
                }

                sb.append(c);
                continue;
            }

            if (c == ']') {
                koseIcinde = false;

                sb.append(c);
                t.add(sb.toString());
                sb.setLength(0);
                continue;
            }

            if (!koseIcinde && (c == ' ' || c == '\t' || c == ',')) {
                if (sb.length() > 0) {
                    t.add(sb.toString());
                    sb.setLength(0);
                }
            } else {
                sb.append(c);
            }
        }

        if (sb.length() > 0) {
            t.add(sb.toString());
        }

        String[] out = new String[t.size()];
        for (int i = 0; i < t.size(); i++) {
            out[i] = t.get(i);
        }

        return out;
    }

    static String satiriKodla(String komutSatiri) {
        String[] tok = tokenlereAyir(komutSatiri);

        if (tok.length == 0) {
            return "";
        }

        String komut = tok[0];

        if (komut.equals("SON")) {
            return "";
        }

        String opcode = opcode(komut);
        if (opcode == null) {
            return "";
        }

        if (komut.equals("D") || komut.equals("DE") || komut.equals("DED")
                || komut.equals("DB") || komut.equals("DBE") || komut.equals("DK") || komut.equals("DKE")) {

            if (tok.length < 2) {
                return "";
            }

            int etNo = etiketCoz(tok[1]);
            if (etNo < 0) {
                return "";
            }

            return opcode + "0101" + minBit(etNo);
        }

        if (komut.equals("OKU")) {
            if (tok.length < 2) {
                return "";
            }

            if (!regMi(tok[1])) {
                return "";
            }

            return opcode + regKod(tok[1]);
        }

        if (komut.equals("DEG")) {
            if (tok.length < 2) {
                return "";
            }

            if (!regMi(tok[1])) {
                return "";
            }

            return opcode + regKod(tok[1]);
        }

        if (komut.equals("YAZ")) {
            if (tok.length < 2) {
                return "";
            }

            return opcode + operandTek(tok[1]);
        }

        if (tok.length >= 3) {
            String hedef = operandTek(tok[1]);
            if (hedef.length() == 0) {
                return "";
            }

            String kaynak = operandTek(tok[2]);
            if (kaynak.length() == 0) {
                return "";
            }

            return opcode + hedef + kaynak;
        }

        return "";
    }

    static String operandTek(String s) {
        s = s.trim();

        if (regMi(s)) {
            return regKod(s);
        }

        if (s.startsWith("[") && s.endsWith("]")) {
            String ic = s.substring(1, s.length() - 1).trim();

            if (!pozitifSayiMi(ic)) {
                return "";
            }

            int adr = Integer.parseInt(ic);
            return "100" + minBit(adr);
        }

        if (!pozitifSayiMi(s)) {
            return "";
        }

        int v = Integer.parseInt(s);
        return minBit(v);
    }

    static boolean regMi(String r) {
        return r.equals("AX") || r.equals("BX") || r.equals("CX") || r.equals("DX");
    }

    static String regKod(String r) {
        if (r.equals("AX")) {
            return "000";
        }
        if (r.equals("BX")) {
            return "001";
        }
        if (r.equals("CX")) {
            return "010";
        }
        if (r.equals("DX")) {
            return "011";
        }
        return "";
    }

    static boolean pozitifSayiMi(String s) {
        if (s == null) {
            return false;
        }

        s = s.trim();

        if (s.length() == 0) {
            return false;
        }

        if (s.charAt(0) == '-') {
            return false;
        }

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c < '0' || c > '9') {
                return false;
            }
        }

        return true;
    }

    static int etiketCoz(String s) {
        s = s.trim();

        if (s.startsWith("ETIKET")) {
            String no = s.substring(6).trim();

            if (!pozitifSayiMi(no)) {
                return -1;
            }

            return Integer.parseInt(no);
        }

        if (!pozitifSayiMi(s)) {
            return -1;
        }

        return Integer.parseInt(s);
    }

    static String minBit(int x) {
        if (x == 0) {
            return "0";
        }
        return Integer.toBinaryString(x);
    }

    static String opcode(String k) {
        if (k.equals("ATM")) {
            return "00000";
        }
        if (k.equals("TOP")) {
            return "00001";
        }
        if (k.equals("CRP")) {
            return "00010";
        }
        if (k.equals("CIK")) {
            return "00011";
        }
        if (k.equals("BOL")) {
            return "00100";
        }
        if (k.equals("VE")) {
            return "00101";
        }
        if (k.equals("VEY")) {
            return "00110";
        }
        if (k.equals("D")) {
            return "00111";
        }
        if (k.equals("DEG")) {
            return "01000";
        }
        if (k.equals("DE")) {
            return "01001";
        }
        if (k.equals("DED")) {
            return "01010";
        }
        if (k.equals("DB")) {
            return "01011";
        }
        if (k.equals("DBE")) {
            return "01100";
        }
        if (k.equals("DK")) {
            return "01101";
        }
        if (k.equals("DKE")) {
            return "01110";
        }
        if (k.equals("OKU")) {
            return "01111";
        }
        if (k.equals("YAZ")) {
            return "10000";
        }
        return null;
    }

    static String dortluGrupla(String bit) {
        StringBuilder sb = new StringBuilder();
        int i = 0;

        while (i < bit.length()) {
            int al = Math.min(4, bit.length() - i);
            sb.append(bit, i, i + al);
            i += al;

            if (i < bit.length()) {
                sb.append(" ");
            }
        }

        return sb.toString();
    }

    static String bittenHex(String bit) {
        StringBuilder sb = new StringBuilder();
        int i = 0;

        while (i < bit.length()) {
            int al = Math.min(4, bit.length() - i);
            String parca = bit.substring(i, i + al);

            while (parca.length() < 4) {
                parca = "0" + parca;
            }

            int v = Integer.parseInt(parca, 2);
            sb.append(Integer.toHexString(v).toUpperCase());

            i += al;
        }

        return sb.toString();
    }
}
