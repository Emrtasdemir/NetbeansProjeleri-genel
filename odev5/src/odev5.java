/*  Programlama Dillerinde kullanılan dinamik veriler arasında bağlı liste de bulunmaktadır.
struct Bagli
int eleman;
int sonraki;
bu veriyapisi kullanılarak bir dizi olușturulacaktır. Klavyeden alınan değerler bu diziye yerlestirilecektir
Diziye yerleștirme işlemi için indeksler random (rastgele) olușturulacaktır (Random Access Memory -
RAM). Bu dizi üzerinde bağlı listeyi taklit eden programl yazınız. Klavyeden eleman girişi
tamamlandıktan sonra dizi içeriği ekrana bağlı liste șeklinde yazılacaktır (Elemanların giriş sirasına
göre). Dizinin boș olan elemanları ekrana yazılmayacaktır.  */


/////////////////////////////////////////

import java.util.Scanner;
import java.util.Random;

class BagliEleman {
    int eleman;    // Elemanın değeri
    int sonraki;   // Sonraki elemanın indeksini tutar

    BagliEleman() {
        eleman = -1;   // Başlangıçta eleman yok
        sonraki = -1;  // Sonraki eleman da yok
    }
}

public class BagliListe {

    public static void main(String[] args) {
        final int BOYUT=10; // Dizinin boyutu sabit
        BagliEleman[] dizi = new BagliEleman[BOYUT]; // BagliEleman türünde dizi
        int ilk =-1;     // İlk elemanın indeksini tutacak
        int onceki = -1;  // Bir önceki elemanın indeksini tutacak

        // Diziyi başlatma (her bir elemanı oluşturma)
        for (int i= 0 ; i<BOYUT ; i++) {
            dizi[i] = new BagliEleman();
        }

        Scanner scanner = new Scanner(System.in);
        Random r = new Random(); // Random nesnesini r olarak oluşturduk

        System.out.print("Kaç eleman eklenecek : ");
        int elemanSayisi =scanner.nextInt();

        // Kullanıcıdan elemanları al ve diziye ekle
        for (int i =0; i<elemanSayisi ; i++) {
            System.out.print("Eleman " + (i + 1) + " : ");
            int eleman=scanner.nextInt();

            // Rastgele bir boş indeks bulma
            int indeks =-1;
            while (indeks == -1) {
                indeks= r.nextInt(BOYUT);  // Rastgele bir indeks seç (r nesnesi kullanılıyor)
                if (dizi[indeks].eleman != -1) {        // Eğer doluysa, tekrar dene
                    indeks=-1;
                }
            }

            dizi[indeks].eleman = eleman;              // Elemanı rastgele indekse ekle

            if (ilk == -1) {                     // İlk eleman mı kontrol et
                ilk =indeks;                    // İlk eleman olarak ayarla
            } else {
                dizi[onceki].sonraki= indeks;   // Öncekini bu elemana bağla
            }

            onceki=indeks;                     // Bir sonraki eleman için öncekiyi güncelle
        }

        // Bağlı listeyi ekrana yazdır
        System.out.println("\nSonuc: ");
        int indeks =  ilk;
        while (indeks != -1) {
            System.out.print(dizi[indeks].eleman + " -- ");
            indeks =dizi[indeks].sonraki; // Sonraki elemana geç
        }
        System.out.println("Null"); // Listenin sonunu belirtmek için
        scanner.close();
    }
}

