package threadornek2;

import java.time.LocalTime;
/*
 * Bu program, çoklu iş parçacıklarını (thread) yönetmek için "Runnable" arayüzünü kullanmaktadır.
 * Runnable arayüzü implemente edilerek thread işlemi başlatılır.
 *
 * Runnable ile Thread Kullanımı:
 * - Java'da çoklu iş parçacıkları oluşturmanın iki yolu vardır:
 *   1. Thread sınıfını genişleterek (extends Thread)
 *   2. Runnable arayüzünü implemente ederek (implements Runnable)
 * - Bu örnekte ikinci yöntem kullanılmaktadır.
 * - Thread sınıfını doğrudan genişletmek yerine, Runnable arayüzü implemente edilmiştir.
 * - Runnable, nesne tabanlı programlama mantığını daha iyi destekler ve çoklu kalıtımı mümkün kılar.
 *
 * Programın İşleyişi:
 * - main metodunda iki farklı thread oluşturulur ve çalıştırılır.
 * - Her bir thread, run() metodu içerisinde 10 defa döngü çalıştırır.
 * - Thread'ler her iterasyonda rastgele (0-1000 ms) bekleme süresi ile duraklatılır.
 * - Thread'ler bağımsız olarak çalışarak birbirlerinden bağımsız şekilde sıralı ya da karışık olarak çalışabilir.
 */
/*
Bu program, çoklu iş parçacığı (multi-threading) kullanarak iki farklı işlemi aynı anda çalıştırmayı gösterir.
Birinci thread (ThreadSaatYaz) sistem saatini ekrana yazdırırken,
İkinci thread (ThreadSayac) 1'den 10'a kadar sayıları ekrana yazdırır.
Thread kullanımı sayesinde iki işlem aynı anda yürütülebilir ve birbirlerini beklemek zorunda kalmazlar.
*/

public class ThreadOrnek2 {
    
    public static void main(String[] args) {
        // ThreadSaatYaz nesnesi oluşturulur ve çalıştırılır
        ThreadSaatYaz t1 = new ThreadSaatYaz();
        t1.start();
        
        // ThreadSayac nesnesi oluşturulur ve çalıştırılır
        ThreadSayac t2 = new ThreadSayac();        
        t2.start();        
    }
}

// Sistem saatini ekrana yazdıran Thread sınıfı
class ThreadSaatYaz extends Thread {
    /*
    run() metodu, 10 kez sistem saatini ekrana yazdırır.
    Her yazdırma arasında rastgele 0-2 saniye arasında bekleme süresi bulunur.
    */
    
    @Override
    public void run() {
        for (int i = 0; i < 10; i++) {
            try {
                // Şu anki sistem saatini al ve ekrana yazdır
                LocalTime time = LocalTime.now();
                System.out.println("Saat: " + time.getHour() + ":" + time.getMinute() + ":" + time.getSecond());
                
                // 0 ile 2000 milisaniye arasında rastgele bekleme süresi belirle
                int bekle = (int) (Math.random() * 2000);
                Thread.sleep(bekle);
            } catch (InterruptedException ex) {
                System.out.println("Thread hatasi: " + ex);
            }
        }
    }
}

// 1'den 10'a kadar sayıları yazdıran Thread sınıfı
class ThreadSayac extends Thread {
    /*
    run() metodu, 1'den 10'a kadar sayıları ekrana yazdırır.
    Her yazdırma arasında rastgele 0-2 saniye arasında bekleme süresi bulunur.
    */
     @Override
     public void run() {
        for (int i = 1; i <= 10; i++) {
            try {
                // Sayıyı ekrana yazdır
                System.out.println(i);
                
                // 0 ile 2000 milisaniye arasında rastgele bekleme süresi belirle
                int bekle = (int) (Math.random() * 2000);
                Thread.sleep(bekle);
            } catch (InterruptedException ex) {
                System.out.println("Thread hatasi: " + ex);
            }
        }
    }
}


