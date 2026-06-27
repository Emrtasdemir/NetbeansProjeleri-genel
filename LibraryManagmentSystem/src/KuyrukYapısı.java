import java.util.Scanner;

public class BasitHastaneKuyrugu {

    public static void main(String[] args) {
        // 10 hastayı tutacak bir dizi oluşturuyoruz
        String[] hastaKuyrugu = new String[10];
        int bas = 0; // Kuyruğun başı (ilk giren hasta)
        int son = 0; // Kuyruğun sonu (son eklenen hasta)

        Scanner scanner = new Scanner(System.in);

        while (true) {
            // Menü
            System.out.println("1. Hasta ekle");
            System.out.println("2. Hasta çıkar");
            System.out.println("3. Kuyruktaki hastaları göster");
            System.out.println("4. Çıkış");
            System.out.print("Seçiminizi yapın: ");
            int secim = scanner.nextInt();
            scanner.nextLine(); // Satır sonunu temizlemek için

            // Switch-case yapısı ile seçimleri yönetiyoruz
            switch (secim) {
                case 1:
                    // Hasta ekleme
                    if (son < hastaKuyrugu.length) {
                        System.out.print("Hasta ismini girin: ");
                        String hasta = scanner.nextLine();
                        hastaKuyrugu[son] = hasta; // Hastayı kuyruğa ekle
                        son++; // Kuyruğun sonunu bir ileriye taşı
                        System.out.println("Hasta eklendi: " + hasta);
                    } else {
                        System.out.println("Kuyruk dolu, daha fazla hasta ekleyemezsiniz.");
                    }
                    break;

                case 2:
                    // Hasta çıkarma
                    if (bas < son) {
                        System.out.println("Hastadan çıkarıldı: " + hastaKuyrugu[bas]);
                        hastaKuyrugu[bas] = null; // Hastayı çıkar
                        bas++; // Kuyruğun başını bir ileriye taşı
                    } else {
                        System.out.println("Kuyruk boş, çıkarılacak hasta yok.");
                    }
                    break;

                case 3:
                    // Kuyruktaki hastaları göster
                    System.out.println("Kuyruktaki hastalar:");
                    if (bas < son) {
                        for (int i = bas; i < son; i++) {
                            System.out.println((i + 1) + ". Hasta: " + hastaKuyrugu[i]);
                        }
                    } else {
                        System.out.println("Kuyrukta hasta yok.");
                    }
                    break;

                case 4:
                    // Programdan çıkış
                    System.out.println("Çıkış yapılıyor...");
                    scanner.close();
                    return; // Programı sonlandırmak için

                default:
                    // Geçersiz seçim
                    System.out.println("Geçersiz seçim. Lütfen 1-4 arasında bir seçim yapın.");
                    break;
            }
        }
    }
}
