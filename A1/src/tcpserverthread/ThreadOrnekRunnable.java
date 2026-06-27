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
package threadornekrunnable;

/*
Thread sınıfından kalıtım ile extends edilmeyip Runnable olarak da implements edilebilir.
Bu durumda ayrı bir Thread nesnesi oluşturulup bu sınıfın nesnesi parametre olarak verilmelidir.
*/
public class ThreadOrnekRunnable implements Runnable { // Runnable arayüzünü implemente eden sınıf

    public static void main(String[] args) {
        ThreadOrnekRunnable nesne1 = new ThreadOrnekRunnable(); // Runnable sınıfından bir nesne oluşturulur
        Thread t1 = new Thread(nesne1); // Thread nesnesi oluşturulup, Runnable nesnesi parametre olarak verilir
        t1.start(); // Thread başlatılır ve run() metodu çağrılır
        
        Thread t2 = new Thread(new ThreadOrnekRunnable()); // Ayrı bir nesne tanımlamadan direkt parametre olarak nesne türetilebilir
        t2.start(); // Thread başlatılır ve run() metodu çağrılır
    }

    @Override
    public void run() { // Thread çalıştırıldığında bu metod devreye girer
        for (int i = 0; i < 10; i++) { // 10 kez çalışacak döngü
            try {
                System.out.println(Thread.currentThread().getName() + " calisiyor. i:" + i); // Çalışan thread'in adını ve sayaç değerini ekrana yazdır
                int bekle = (int) (Math.random() * 1000); // 0 ile 1000 milisaniye (0-1 saniye) arasında rastgele bekleme süresi belirlenir
                Thread.sleep(bekle); // Thread belirlenen süre boyunca uyutulur
            } catch (InterruptedException ex) { // Thread kesintiye uğrarsa hata yakalanır
                System.out.println("Thread hatasi" + ex); // Hata mesajı yazdırılır
            }
        }
    }
}
