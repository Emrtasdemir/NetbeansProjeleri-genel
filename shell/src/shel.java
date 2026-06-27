
public class BasitShellSort {

    public static void main(String[] args) {
        // Sıralanacak dizi
        int[] dizi = {38, 27, 43, 3, 9, 82, 10};

        // Sırasız diziyi ekrana yazdır
        System.out.println("Sırasız Dizi:");
        for (int i = 0; i < dizi.length; i++) {
            System.out.print(dizi[i] + " ");
        }
        System.out.println(); // Bir satır boşluk ekleyelim

        // Shell Sort ile sıralama yap
        shellSort(dizi);

        // Sıralı diziyi ekrana yazdır
        System.out.println("Sıralı Dizi:");
        for (int i = 0; i < dizi.length; i++) {
            System.out.print(dizi[i] + " ");
        }
    }

    // Shell Sort metodu
    public static void shellSort(int[] dizi) {
        int boyut = dizi.length / 2; // Başlangıç boyutu (mesafe)

        // Boyut 1 olana kadar sıralama yap
        while (boyut > 0) {
            for (int i = boyut; i < dizi.length; i++) {
                int temp = dizi[i]; // Geçici bir değişkende elemanı tutuyoruz
                int j = i;

                // Elemanı doğru pozisyona yerleştirmek için karşılaştırma yap
                while (j >= boyut && dizi[j - boyut] > temp) {
                    dizi[j] = dizi[j - boyut]; // Elemanları yer değiştir
                    j -= boyut; // İndeksi boyut kadar geri al
                }

                // Geçici elemanı doğru pozisyona yerleştir
                dizi[j] = temp;
            }

            boyut = boyut / 2; // Boyut değerini yarıya indir
        }
    }
}
