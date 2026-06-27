import java.util.ArrayList;
import java.util.List;

// Düğüm sınıfı
class Dugum {
    char karakter;
    int frekans;
    Dugum sol;
    Dugum sag;

    Dugum(char karakter, int frekans) {
        this.karakter = karakter;
        this.frekans = frekans;
        this.sol = null;
        this.sag = null;
    }
}

public class BasitHuffman {

    // Karakterlerin frekanslarını hesaplayan fonksiyon
    public static int[] frekansHesapla(String metin) {
        int[] frekanslar = new int[256]; // ASCII karakterleri için
        for (int i = 0; i < metin.length(); i++) {
            frekanslar[metin.charAt(i)]++;
        }
        return frekanslar;
    }

    // Min düğümü bulan fonksiyon (listeyi kullanarak)
    public static Dugum minDugumBul(List<Dugum> liste) {
        int minIndex = 0;
        for (int i = 1; i < liste.size(); i++) {
            if (liste.get(i).frekans < liste.get(minIndex).frekans) {
                minIndex = i;
            }
        }
        return liste.remove(minIndex); // Min düğümü listeden çıkar ve döndür
    }

    // Huffman ağacı oluşturma fonksiyonu
    public static Dugum agacOlustur(String metin) {
        int[] frekanslar = frekansHesapla(metin);
        List<Dugum> dugumListesi = new ArrayList<>();

        // Frekansları düğümlere dönüştür
        for (int i = 0; i < frekanslar.length; i++) {
            if (frekanslar[i] > 0) {
                dugumListesi.add(new Dugum((char) i, frekanslar[i]));
            }
        }

        // Ağaç oluştur
        while (dugumListesi.size() > 1) {
            Dugum sol = minDugumBul(dugumListesi);
            Dugum sag = minDugumBul(dugumListesi);
            Dugum birlesik = new Dugum('\0', sol.frekans + sag.frekans);
            birlesik.sol = sol;
            birlesik.sag = sag;
            dugumListesi.add(birlesik);
        }

        return dugumListesi.get(0); // Kök düğüm
    }

    // Huffman kodlarını oluşturan fonksiyon
    public static void kodlariOlustur(Dugum dugum, String kod, String[] kodlar) {
        if (dugum == null) return;
        if (dugum.sol == null && dugum.sag == null) { // Yaprak düğüm
            kodlar[dugum.karakter] = kod;
        }
        kodlariOlustur(dugum.sol, kod + "0", kodlar);
        kodlariOlustur(dugum.sag, kod + "1", kodlar);
    }

    public static void main(String[] args) {
        String metin = "huffman kodlama";

        // Huffman ağacını oluştur
        Dugum kok = agacOlustur(metin);

        // Kodları oluştur
        String[] kodlar = new String[256];
        kodlariOlustur(kok, "", kodlar);

        // Kodlanmış metni yazdır
        System.out.println("Huffman Kodları:");
        for (int i = 0; i < kodlar.length; i++) {
            if (kodlar[i] != null) {
                System.out.println((char) i + ": " + kodlar[i]);
            }
        }

        // Metni kodla
        StringBuilder kodlanmisMetin = new StringBuilder();
        for (int i = 0; i < metin.length(); i++) {
            kodlanmisMetin.append(kodlar[metin.charAt(i)]);
        }
        System.out.println("Kodlanmış Metin: " + kodlanmisMetin);
    }
}
