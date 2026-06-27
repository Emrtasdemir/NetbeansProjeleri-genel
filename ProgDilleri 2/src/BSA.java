import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

class Dugum {
    int veri;
    int sol;
    int sag;
}

public class BSA {

    static Dugum[] dizi;
    static int kok = -1;
    static int boyut;
    static int elemanSayisi = 0;

    public static void main(String[] args) {
        Scanner klavye = new Scanner(System.in);

        System.out.print("Dizi boyutunu giriniz: ");
        boyut = klavye.nextInt();
        klavye.nextLine();

        dizi = new Dugum[boyut];

        int i = 0;
        while (i < boyut) {
            dizi[i] = new Dugum();
            dizi[i].veri = -1;
            dizi[i].sol = -1;
            dizi[i].sag = -1;
            i++;
        }

        System.out.print("Dosya yolunu giriniz: ");
        String dosyaYolu = klavye.nextLine();

        dosyadanOku(dosyaYolu);

        int secim;
        do {
            System.out.println();
            System.out.println("1 - Ekle");
            System.out.println("2 - Ara");
            System.out.println("3 - Sil");
            System.out.println("4 - PreOrder");
            System.out.println("5 - InOrder");
            System.out.println("6 - PostOrder");
            System.out.println("7 - Diziyi Goster");
            System.out.println("0 - Cikis");
            System.out.print("Seciminiz: ");
            secim = klavye.nextInt();

            if (secim == 1) {
                System.out.print("Eklenecek sayiyi giriniz: ");
                int sayi = klavye.nextInt();
                if (ekle(sayi)) {
                    System.out.println("Sayi eklendi.");
                } else {
                    System.out.println("Dizi dolu oldugu icin ekleme yapilamadi.");
                }
            }
            else if (secim == 2) {
                System.out.print("Aranacak sayiyi giriniz: ");
                int sayi = klavye.nextInt();
                int sonuc = ara(kok, sayi);

                if (sonuc == -1) {
                    System.out.println("Sayi bulunamadi.");
                } else {
                    System.out.println("Sayi bulundu. Indeks: " + sonuc);
                }
            }
            else if (secim == 3) {
                System.out.print("Silinecek sayiyi giriniz: ");
                int sayi = klavye.nextInt();

                if (ara(kok, sayi) == -1) {
                    System.out.println("Sayi bulunamadi.");
                } else {
                    kok = sil(kok, sayi);
                    System.out.println("Sayi silindi.");
                }
            }
            else if (secim == 4) {
                System.out.print("PreOrder: ");
                preOrder(kok);
                System.out.println();
            }
            else if (secim == 5) {
                System.out.print("InOrder: ");
                inOrder(kok);
                System.out.println();
            }
            else if (secim == 6) {
                System.out.print("PostOrder: ");
                postOrder(kok);
                System.out.println();
            }
            else if (secim == 7) {
                diziyiGoster();
            }
            else if (secim == 0) {
                System.out.println("Program sonlandi.");
            }
            else {
                System.out.println("Gecersiz secim yaptiniz.");
            }

        } while (secim != 0);

        klavye.close();
    }

    static void dosyadanOku(String dosyaYolu) {
        try {
            File dosya = new File(dosyaYolu);
            Scanner oku = new Scanner(dosya);

            int sayac = 0;

            while (oku.hasNextInt()) {
                int sayi = oku.nextInt();

                if (ekle(sayi)) {
                    sayac++;
                } else {
                    System.out.println("Dizi doldugu icin daha fazla veri eklenemedi.");
                    break;
                }
            }

            oku.close();
            System.out.println("Dosyadan " + sayac + " adet sayi yuklendi.");

        } catch (FileNotFoundException e) {
            System.out.println("Dosya bulunamadi.");
        }
    }

    static boolean ekle(int sayi) {
        if (elemanSayisi == boyut) {
            return false;
        }

        int yeniIndeks = rastgeleBosIndeksBul();

        if (yeniIndeks == -1) {
            return false;
        }

        dizi[yeniIndeks].veri = sayi;
        dizi[yeniIndeks].sol = -1;
        dizi[yeniIndeks].sag = -1;

        if (kok == -1) {
            kok = yeniIndeks;
            elemanSayisi++;
            return true;
        }

        int gez = kok;
        int onceki = -1;

        while (gez != -1) {
            onceki = gez;

            if (sayi < dizi[gez].veri) {
                gez = dizi[gez].sol;
            } else {
                gez = dizi[gez].sag;
            }
        }

        if (sayi < dizi[onceki].veri) {
            dizi[onceki].sol = yeniIndeks;
        } else {
            dizi[onceki].sag = yeniIndeks;
        }

        elemanSayisi++;
        return true;
    }

    static int rastgeleBosIndeksBul() {
        if (elemanSayisi == boyut) {
            return -1;
        }

        int baslangic = (int)(Math.random() * boyut);

        int i = baslangic;
        while (i < boyut) {
            if (dizi[i].veri == -1) {
                return i;
            }
            i++;
        }

        i = 0;
        while (i < baslangic) {
            if (dizi[i].veri == -1) {
                return i;
            }
            i++;
        }

        return -1;
    }

    static int ara(int indeks, int sayi) {
        if (indeks == -1) {
            return -1;
        }

        if (dizi[indeks].veri == sayi) {
            return indeks;
        }

        if (sayi < dizi[indeks].veri) {
            return ara(dizi[indeks].sol, sayi);
        } else {
            return ara(dizi[indeks].sag, sayi);
        }
    }

    static int sil(int indeks, int sayi) {
        if (indeks == -1) {
            return -1;
        }

        if (sayi < dizi[indeks].veri) {
            dizi[indeks].sol = sil(dizi[indeks].sol, sayi);
            return indeks;
        }

        if (sayi > dizi[indeks].veri) {
            dizi[indeks].sag = sil(dizi[indeks].sag, sayi);
            return indeks;
        }

        if (dizi[indeks].sol == -1 && dizi[indeks].sag == -1) {
            dugumuTemizle(indeks);
            elemanSayisi--;
            return -1;
        }

        if (dizi[indeks].sol == -1 && dizi[indeks].sag != -1) {
            int temp = dizi[indeks].sag;
            dugumuTemizle(indeks);
            elemanSayisi--;
            return temp;
        }

        if (dizi[indeks].sol != -1 && dizi[indeks].sag == -1) {
            int temp = dizi[indeks].sol;
            dugumuTemizle(indeks);
            elemanSayisi--;
            return temp;
        }

        int minIndeks = enKucukBul(dizi[indeks].sag);
        dizi[indeks].veri = dizi[minIndeks].veri;
        dizi[indeks].sag = sil(dizi[indeks].sag, dizi[minIndeks].veri);

        return indeks;
    }

    static int enKucukBul(int indeks) {
        int gez = indeks;

        while (dizi[gez].sol != -1) {
            gez = dizi[gez].sol;
        }

        return gez;
    }

    static void dugumuTemizle(int indeks) {
        dizi[indeks].veri = -1;
        dizi[indeks].sol = -1;
        dizi[indeks].sag = -1;
    }

    static void preOrder(int indeks) {
        if (indeks != -1) {
            System.out.print(dizi[indeks].veri + " ");
            preOrder(dizi[indeks].sol);
            preOrder(dizi[indeks].sag);
        }
    }

    static void inOrder(int indeks) {
        if (indeks != -1) {
            inOrder(dizi[indeks].sol);
            System.out.print(dizi[indeks].veri + " ");
            inOrder(dizi[indeks].sag);
        }
    }

    static void postOrder(int indeks) {
        if (indeks != -1) {
            postOrder(dizi[indeks].sol);
            postOrder(dizi[indeks].sag);
            System.out.print(dizi[indeks].veri + " ");
        }
    }

    static void diziyiGoster() {
        int i = 0;

        System.out.println();
        System.out.println("Indeks\tVeri\tSol\tSag");

        while (i < boyut) {
            System.out.println(i + "\t" + dizi[i].veri + "\t" + dizi[i].sol + "\t" + dizi[i].sag);
            i++;
        }

        System.out.println("Kok indeks: " + kok);
    }
}
