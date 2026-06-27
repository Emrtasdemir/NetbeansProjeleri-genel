import java.util.Random;

public class SıralamaKarşılaştırma {
    public static void main(String[] args) {
        // 100 rastgele sayı oluştur
        int[] dizi = rastgeleDiziOlustur(10000);

        // Bubble Sort zamanı ölç
        int bubbleZaman = olcBubble(dizi.clone());

        // Insertion Sort zamanı ölç
        int insertionZaman = olcInsertion(dizi.clone());

        // Merge Sort zamanı ölç
        int mergeZaman = olcMerge(dizi.clone());

        // Selection Sort zamanı ölç
        int selectionZaman = olcSelection(dizi.clone());

        // Sonuçları ekrana yazdır
        System.out.println("Sıralama Algoritmaları Karşılaştırması (ms):");
        System.out.println("Bubble Sort Zamanı: " + bubbleZaman);
        System.out.println("Insertion Sort Zamanı: " + insertionZaman);
        System.out.println("Merge Sort Zamanı: " + mergeZaman);
        System.out.println("Selection Sort Zamanı: " + selectionZaman);
    }

    public static int[] rastgeleDiziOlustur(int boyut) {
        Random random = new Random();
        int[] dizi = new int[boyut];
        for (int i = 0; i < boyut; i++) {
            dizi[i] = random.nextInt(1000); // 0-999 arasında rastgele sayılar
        }
        return dizi;
    }

    public static int olcBubble(int[] dizi) {
        int bas = (int) System.currentTimeMillis();
        bubbleSort(dizi);
        int son = (int) System.currentTimeMillis();
        return son - bas;
    }

    public static int olcInsertion(int[] dizi) {
        int bas = (int) System.currentTimeMillis();
        insertionSort(dizi);
        int son = (int) System.currentTimeMillis();
        return son - bas;
    }

    public static int olcMerge(int[] dizi) {
        int bas = (int) System.currentTimeMillis();
        mergeSort(dizi, 0, dizi.length - 1);
        int son = (int) System.currentTimeMillis();
        return son - bas;
    }

    public static int olcSelection(int[] dizi) {
        int bas = (int) System.currentTimeMillis();
        selectionSort(dizi);
        int son = (int) System.currentTimeMillis();
        return son - bas;
    }

    // Bubble Sort algoritması
    public static void bubbleSort(int[] dizi) {
        int n = dizi.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (dizi[j] > dizi[j + 1]) {
                    int temp = dizi[j];
                    dizi[j] = dizi[j + 1];
                    dizi[j + 1] = temp;
                }
            }
        }
    }

    // Insertion Sort algoritması
    public static void insertionSort(int[] dizi) {
        int n = dizi.length;
        for (int i = 1; i < n; i++) {
            int key = dizi[i];
            int j = i - 1;
            while (j >= 0 && dizi[j] > key) {
                dizi[j + 1] = dizi[j];
                j--;
            }
            dizi[j + 1] = key;
        }
    }

    // Merge Sort algoritması
    public static void mergeSort(int[] dizi, int sol, int sag) {
        if (sol < sag) {
            int orta = sol + (sag - sol) / 2;
            mergeSort(dizi, sol, orta);
            mergeSort(dizi, orta + 1, sag);
            merge(dizi, sol, orta, sag);
        }
    }

    public static void merge(int[] dizi, int sol, int orta, int sag) {
        int n1 = orta - sol + 1;
        int n2 = sag - orta;

        int[] solDizi = new int[n1];
        int[] sagDizi = new int[n2];

        for (int i = 0; i < n1; ++i)
            solDizi[i] = dizi[sol + i];
        for (int j = 0; j < n2; ++j)
            sagDizi[j] = dizi[orta + 1 + j];

        int i = 0, j = 0;
        int k = sol;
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

        while (i < n1) {
            dizi[k] = solDizi[i];
            i++;
            k++;
        }

        while (j < n2) {
            dizi[k] = sagDizi[j];
            j++;
            k++;
        }
    }

    // Selection Sort algoritması
    public static void selectionSort(int[] dizi) {
        int n = dizi.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (dizi[j] < dizi[minIdx]) {
                    minIdx = j;
                }
            }
            int temp = dizi[minIdx];
            dizi[minIdx] = dizi[i];
            dizi[i] = temp;
        }
    }
}

