import java.util.Scanner;

public class QuickSort {

    // Ana quick sort fonksiyonu
    public static void quickSort(int[] dizi, int sol, int sag) {
        if (sol < sag) {
            // Pivot elemanı seç ve böl
            int orta = pivot(dizi, sol, sag);

            // Sol ve sağ alt diziler için recursive çağrılar yap
            quickSort(dizi, sol, orta - 1);
            quickSort(dizi, orta + 1, sag);
        }
    }

    // Pivot elemanı yerleştiren ve diziyi bölerek pivotun indexini döndüren fonksiyon
    public static int pivot(int[] dizi, int sol, int sag) {
        int pivot = dizi[sag];  // Son elemanı pivot olarak seç
        int i = sol - 1;  // Sol başlangıç noktası

        for (int j = sol; j < sag; j++) {
            // Eğer eleman pivottan küçükse
            if (dizi[j] <= pivot) {
                i++;
                // Elemanları yer değiştir
                int temp = dizi[i];
                dizi[i] = dizi[j];
                dizi[j] = temp;
            }
        }

        // Pivotu doğru yerine yerleştir
        int temp = dizi[i + 1];
        dizi[i + 1] = dizi[sag];
        dizi[sag] = temp;

        return i + 1;  // Pivotun indexini döndür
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

        // Quick sort'u uygula
        quickSort(dizi, 0, dizi.length - 1);

        // Sıralı diziyi yazdır
        System.out.println("\nSıralanmış Dizi:");
        for (int eleman : dizi) {
            System.out.print(eleman + " ");
        }

        scanner.close();
    }
}
