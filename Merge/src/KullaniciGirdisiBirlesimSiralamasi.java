public class MergeSort {

    // Ana merge sort fonksiyonu
    public static void mergeSort(int[] dizi, int sol, int sag) {
        if (sol < sag) {
            int orta = (sol + sag) / 2; // Ortayı bul

            mergeSort(dizi, sol, orta); // Sol yarıyı sırala
            mergeSort(dizi, orta + 1, sag); // Sağ yarıyı sırala

            merge(dizi, sol, orta, sag); // İki yarıyı birleştir
        }
    }

    // Merge işlemi: iki sıralı alt diziyi birleştirir
    public static void merge(int[] dizi, int sol, int orta, int sag) {
        int n1 = orta - sol + 1;  // Sol yarının uzunluğu
        int n2 = sag - orta;      // Sağ yarının uzunluğu

        // Sol ve sağ dizilerini oluştur
        int[] solDizi = new int[n1];
        int[] sagDizi = new int[n2];

        // Sol diziyi doldur
        for (int i = 0; i < n1; i++) {
            solDizi[i] = dizi[sol + i];
        }

        // Sağ diziyi doldur
        for (int i = 0; i < n2; i++) {
            sagDizi[i] = dizi[orta + 1 + i];
        }

        int i = 0, j = 0, k = sol;

        // Her iki diziyi karşılaştırarak küçük olanı ana diziye koy
        while (i < n1 && j < n2) {
            if (solDizi[i] <= sagDizi[j]) {
                dizi[k] = solDizi[i];
                i++;
            } else {
                dizi[k] = sagDizi[j];
                j++;
            }
            k++;
        }

        // Sol dizide kalan elemanları ekle
        while (i < n1) {
            dizi[k] = solDizi[i];
            i++;
            k++;
        }

        // Sağ dizide kalan elemanları ekle
        while (j < n2) {
            dizi[k] = sagDizi[j];
            j++;
            k++;
        }
    }

    public static void main(String[] args) {
        int[] dizi = {38, 27, 43, 3, 9, 82, 10}; // Örnek dizi
        System.out.println("Orijinal Dizi:");
        for (int eleman : dizi) {
            System.out.print(eleman + " ");
        }

        // Merge sort'u uygula
        mergeSort(dizi, 0, dizi.length - 1);

        System.out.println("\nSıralanmış Dizi:");
        for (int eleman : dizi) {
            System.out.print(eleman + " ");
        }
    }
}



/////////////////kullanıcı gırdısı ıle    ///////////////////////////////////

import java.util.Scanner;

public class MergeSort {

    // Ana merge sort fonksiyonu
    public static void mergeSort(int[] dizi, int sol, int sag) {
        if (sol < sag) {
            int orta = (sol + sag) / 2; // Ortayı bul

            mergeSort(dizi, sol, orta); // Sol yarıyı sırala
            mergeSort(dizi, orta + 1, sag); // Sağ yarıyı sırala

            merge(dizi, sol, orta, sag); // İki yarıyı birleştir
        }
    }

    // Merge işlemi: iki sıralı alt diziyi birleştirir
    public static void merge(int[] dizi, int sol, int orta, int sag) {
        int n1 = orta - sol + 1;  // Sol yarının uzunluğu
        int n2 = sag - orta;      // Sağ yarının uzunluğu

        // Sol ve sağ dizilerini oluştur
        int[] solDizi = new int[n1];
        int[] sagDizi = new int[n2];

        // Sol diziyi doldur
        for (int i = 0; i < n1; i++) {
            solDizi[i] = dizi[sol + i];
        }

        // Sağ diziyi doldur
        for (int i = 0; i < n2; i++) {
            sagDizi[i] = dizi[orta + 1 + i];
        }

        int i = 0, j = 0, k = sol;

        // Her iki diziyi karşılaştırarak küçük olanı ana diziye koy
        while (i < n1 && j < n2) {
            if (solDizi[i] <= sagDizi[j]) {
                dizi[k] = solDizi[i];
                i++;
            } else {
                dizi[k] = sagDizi[j];
                j++;
            }
            k++;
        }

        // Sol dizide kalan elemanları ekle
        while (i < n1) {
            dizi[k] = solDizi[i];
            i++;
            k++;
        }

        // Sağ dizide kalan elemanları ekle
        while (j < n2) {
            dizi[k] = sagDizi[j];
            j++;
            k++;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Kullanıcıdan dizi boyutunu al
        System.out.print("Sıralamak için dizinin eleman sayısını girin: ");
        int n = scanner.nextInt();

        int[] dizi = new int[n];

        // Kullanıcıdan diziyi al
        System.out.println("Dizinin elemanlarını girin:");
        for (int i = 0; i < n; i++) {
            System.out.print("Eleman " + (i + 1) + ": ");
            dizi[i] = scanner.nextInt();
        }

        // Merge sort'u uygula
        mergeSort(dizi, 0, dizi.length - 1);

        // Sıralı diziyi yazdır
        System.out.println("\nSıralanmış Dizi:");
        for (int eleman : dizi) {
            System.out.print(eleman + " ");
        }

        scanner.close();
    }
}
