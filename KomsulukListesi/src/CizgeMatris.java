import java.util.Scanner;

class CizgeMatris {
    private int[][] komsulukMatrisi; // Komşuluk matrisini saklamak için 2D dizi
    private int dugumSayisi;

    // Yapıcı: Çizgeyi başlatır
    public CizgeMatris(int dugumSayisi) {
        this.dugumSayisi = dugumSayisi;
        komsulukMatrisi = new int[dugumSayisi][dugumSayisi];
    }

    // Çizgeye yönsüz kenar ekleme fonksiyonu
    public void kenarEkle(int kaynak, int hedef) {
        komsulukMatrisi[kaynak][hedef] = 1; // Kaynak -> Hedef
      //  komsulukMatrisi[hedef][kaynak] = 1; // Hedef -> Kaynak
    }

    // Komşuluk matrisini yazdırma fonksiyonu
    public void matrisiYazdir() {
        System.out.println("Komşuluk Matrisi:");
        for (int i = 0; i < dugumSayisi; i++) {
            for (int j = 0; j < dugumSayisi; j++) {
                System.out.print(komsulukMatrisi[i][j] + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Kullanıcıdan düğüm sayısını al
        System.out.print("Düğüm sayısını girin: ");
        int dugumSayisi = scanner.nextInt();

        // Çizgeyi oluştur
        CizgeMatris cizge = new CizgeMatris(dugumSayisi);

        // Kullanıcıdan kenar sayısını al
        System.out.print("Kenar sayısını girin: ");
        int kenarSayisi = scanner.nextInt();

        // Kenar bilgilerini kullanıcıdan al
        System.out.println("Kenar bilgilerini girin (örn:(kaynakDugum [boşluk] hedefDugum) ):");
        for (int i = 0; i < kenarSayisi; i++) {
            int kaynak = scanner.nextInt();
            int hedef = scanner.nextInt();
            cizge.kenarEkle(kaynak, hedef); // Kenar ekleniyor (yönsüz)
        }
        // Komşuluk matrisini yazdır
        cizge.matrisiYazdir();

        scanner.close();
    }
}


/*

import java.util.Scanner;

//Yönlü cizge

public class Cizge {
    private int[][] komsulukListesi; // Çizgeyi saklamak için 2D dizi
    private int dugumSayisi;

    // Yapıcı: Çizgeyi başlatır
    public Cizge(int dugumSayisi) {
        this.dugumSayisi = dugumSayisi;
        komsulukListesi = new int[dugumSayisi][dugumSayisi];
    }

    // Çizgeye kenar ekleme fonksiyonu
    public void kenarEkle(int kaynak, int hedef, boolean yonluMu) {
        komsulukListesi[kaynak][hedef] = 1; // Kaynak -> Hedef

        if (!yonluMu) {
            komsulukListesi[hedef][kaynak] = 1; // Hedef -> Kaynak (Yönlendirilmemiş)
        }
    }

    // Çizgeyi yazdırma fonksiyonu
    public void cizgeyiYazdir() {
        for (int i = 0; i < dugumSayisi; i++) {
            System.out.print(i + " -> ");
            for (int j = 0; j < dugumSayisi; j++) {
                if (komsulukListesi[i][j] == 1) {
                    System.out.print(j + " ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Kullanıcıdan düğüm sayısını al
        System.out.print("Düğüm sayısını girin: ");
        int dugumSayisi = scanner.nextInt();

        // Çizgeyi oluştur
        Cizge cizge = new Cizge(dugumSayisi);

        // Kullanıcıdan kenar sayısını al
        System.out.print("Kenar sayısını girin: ");
        int kenarSayisi = scanner.nextInt();

        // Kenar bilgilerini kullanıcıdan al
        System.out.println("Kenar bilgilerini girin (kaynak hedef yonluMu [1/0]):");
        for (int i = 0; i < kenarSayisi; i++) {
            int kaynak = scanner.nextInt();
            int hedef = scanner.nextInt();
            int yonluMu = scanner.nextInt(); // 1: yönlü, 0: yönsüz

            cizge.kenarEkle(kaynak, hedef, yonluMu == 1);
        }

        // Çizgeyi yazdır
        System.out.println("Komşuluk Listesi:");
        cizge.cizgeyiYazdir();

        scanner.close();
    }
}
 */

/*
//Yönsüz

import java.util.Scanner;

class Cizge {
    private int[][] komsulukListesi; // Çizgeyi saklamak için 2D dizi
    private int dugumSayisi;

    // Yapıcı: Çizgeyi başlatır
    public Cizge(int dugumSayisi) {
        this.dugumSayisi = dugumSayisi;
        komsulukListesi = new int[dugumSayisi][dugumSayisi];
    }

    // Çizgeye yönsüz kenar ekleme fonksiyonu
    public void kenarEkle(int kaynak, int hedef) {
        komsulukListesi[kaynak][hedef] = 1; // Kaynak -> Hedef
        komsulukListesi[hedef][kaynak] = 1; // Hedef -> Kaynak
    }

    // Çizgeyi yazdırma fonksiyonu
    public void cizgeyiYazdir() {
        for (int i = 0; i < dugumSayisi; i++) {
            System.out.print(i + " -> ");
            for (int j = 0; j < dugumSayisi; j++) {
                if (komsulukListesi[i][j] == 1) {
                    System.out.print(j + " ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Kullanıcıdan düğüm sayısını al
        System.out.print("Düğüm sayısını girin: ");
        int dugumSayisi = scanner.nextInt();

        // Çizgeyi oluştur
        Cizge cizge = new Cizge(dugumSayisi);

        // Kullanıcıdan kenar sayısını al
        System.out.print("Kenar sayısını girin: ");
        int kenarSayisi = scanner.nextInt();

        // Kenar bilgilerini kullanıcıdan al
        System.out.println("Kenar bilgilerini girin (kaynak hedef):");
        for (int i = 0; i < kenarSayisi; i++) {
            int kaynak = scanner.nextInt();
            int hedef = scanner.nextInt();
            cizge.kenarEkle(kaynak, hedef); // Kenar ekleniyor (yönsüz)
        }

        // Çizgeyi yazdır
        System.out.println("Komşuluk Listesi:");
        cizge.cizgeyiYazdir();

        scanner.close();
    }
}
*/
