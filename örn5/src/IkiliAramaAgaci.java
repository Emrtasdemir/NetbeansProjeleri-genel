import java.util.Scanner;
import java.util.ArrayList;

class Dugum {
    int veri;
    Dugum sol, sag;

    public Dugum(int veri) {
        this.veri = veri;
        this.sol = null;
        this.sag = null;
    }
}

public class IkiliAramaAgaci {
    Dugum kok;

    public IkiliAramaAgaci() {
        kok = null;
    }

    // Düğüm ekleme
    public void ekle(int veri) {
        if (kok == null) {
            kok = new Dugum(veri);
        } else {
            Dugum mevcut = kok;
            while (true) {
                if (veri < mevcut.veri) {
                    if (mevcut.sol == null) {
                        mevcut.sol = new Dugum(veri);
                        break;
                    }
                    mevcut = mevcut.sol;
                } else if (veri > mevcut.veri) {
                    if (mevcut.sag == null) {
                        mevcut.sag = new Dugum(veri);
                        break;
                    }
                    mevcut = mevcut.sag;
                } else {
                    break; // Aynı değeri eklemiyoruz.
                }
            }
        }
    }

    // Düğüm sırasıyla listeleme
    private void dugumleriListele(Dugum dugum, ArrayList<Dugum> dugumler) {
        if (dugum != null) {
            dugumler.add(dugum);
            dugumleriListele(dugum.sol, dugumler);
            dugumleriListele(dugum.sag, dugumler);
        }
    }

    // Basit matris yazdırma
    public void matrisYazdir() {
        ArrayList<Dugum> dugumler = new ArrayList<>();
        dugumleriListele(kok, dugumler);

        int boyut = dugumler.size();
        int[][] matris = new int[boyut][boyut];

        // Matrisin tümünü 0 olarak başlat
        for (int i = 0; i < boyut; i++) {
            for (int j = 0; j < boyut; j++) {
                matris[i][j] = 0;
            }
        }

        // Bağlantıları işaretle
        for (int i = 0; i < boyut; i++) {
            Dugum dugum = dugumler.get(i);
            // Sol çocuk varsa, bu bağlantıyı işaretle
            if (dugum.sol != null) {
                int solIndex = dugumler.indexOf(dugum.sol);
                matris[i][solIndex] = 1; // Sol bağlantıyı işaretle
            }
            // Sağ çocuk varsa, bu bağlantıyı işaretle
            if (dugum.sag != null) {
                int sagIndex = dugumler.indexOf(dugum.sag);
                matris[i][sagIndex] = 1; // Sağ bağlantıyı işaretle
            }
        }

        // Matrisi yazdır
        System.out.println("Gecis Matrisi:");
        for (int i = 0; i < boyut; i++) {
            for (int j = 0; j < boyut; j++) {
                System.out.print(matris[i][j] + " ");
            }
            System.out.println();
        }
    }

    // Arama işlemi
    public void ara(int veri) {
        Dugum mevcut = kok;
        while (mevcut != null) {
            if (veri == mevcut.veri) {
                System.out.println("Veri bulundu.");
                return;
            } else if (veri < mevcut.veri) {
                mevcut = mevcut.sol;
            } else {
                mevcut = mevcut.sag;
            }
        }
        System.out.println("Veri bulunamadı.");
    }

    // Silme işlemi
    public void sil(int veri) {
        kok = silDugum(kok, veri);
    }

    private Dugum silDugum(Dugum dugum, int veri) {
        if (dugum == null) {
            return null;
        }
        if (veri < dugum.veri) {
            dugum.sol = silDugum(dugum.sol, veri);
        } else if (veri > dugum.veri) {
            dugum.sag = silDugum(dugum.sag, veri);
        } else {
            if (dugum.sol == null) {
                return dugum.sag;
            } else if (dugum.sag == null) {
                return dugum.sol;
            }

            Dugum min = dugum.sag;
            while (min.sol != null) {
                min = min.sol;
            }
            dugum.veri = min.veri;
            dugum.sag = silDugum(dugum.sag, min.veri);
        }
        return dugum;
    }

    // Yazdırma işlemi
    public void yazdir() {
        yazdirDugum(kok);
        System.out.println();
    }

    private void yazdirDugum(Dugum dugum) {
        if (dugum != null) {
            yazdirDugum(dugum.sol);
            System.out.print(dugum.veri + " ");
            yazdirDugum(dugum.sag);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        IkiliAramaAgaci agac = new IkiliAramaAgaci();

        while (true) {
            System.out.println("\n1. Veri Ekle\n2. Veri Ara\n3. Veri Sil\n4. Yazdır\n5. Matris Olarak Yazdır\n6. Cikis");
            System.out.print("Seciminiz: ");
            int secim = scanner.nextInt();

            if (secim == 1) {
                System.out.print("Eklenecek veri: ");
                int veri = scanner.nextInt();
                agac.ekle(veri);
            } else if (secim == 2) {
                System.out.print("Aranacak veri: ");
                int veri = scanner.nextInt();
                agac.ara(veri);
            } else if (secim == 3) {
                System.out.print("Silinecek veri: ");
                int veri = scanner.nextInt();
                agac.sil(veri);
            } else if (secim == 4) {
                System.out.println("Agac elemanları: ");
                agac.yazdir();
            } else if (secim == 5) {
                agac.matrisYazdir();
            } else if (secim == 6) {
                System.out.println("Cikis yapılıyor...");
                break;
            } else {
                System.out.println("Gecersiz secim.");
            }
        }

        scanner.close();
    }
}

