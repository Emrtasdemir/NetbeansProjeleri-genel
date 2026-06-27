/*
 * Bu program, çoklu iş parçacıklarını (thread) kullanarak eşzamanlı işlemler yapmayı gösterir.
 * Thread sınıfından türetilerek birden fazla iş parçacığı başlatılır ve bağımsız olarak çalıştırılır.
 *
 * Programın İşleyişi:
 * - main metodu içinde iki farklı Thread nesnesi oluşturulur.
 * - Her bir thread, run() metodunu çağırarak bağımsız çalışmaya başlar.
 * - run() metodu, her thread'in 10 kez çalışmasını ve rastgele bir süre uyumasını sağlar.
 * - Thread'ler birbirinden bağımsız olarak çalışır, biri uyurken diğeri çalışmaya devam edebilir.
 */
package threadornek; // Paket tanımlaması

public class ThreadOrnek extends Thread { // Thread sınıfından kalıtım alınarak çoklu iş parçacığı (thread) oluşturulur
    
    public static void main(String[] args) {
        
        // Aynı sınıftan 2 farklı nesne oluşturulur
        // Her iki nesne de Thread sınıfından override edilen run() metodunu çağırır.
        ThreadOrnek thread1 = new ThreadOrnek(); // İlk thread nesnesi oluşturulur
        ThreadOrnek thread2 = new ThreadOrnek(); // İkinci thread nesnesi oluşturulur
        
        thread1.start(); // thread1 başlatılır, run() metodu çağrılır
        thread2.start(); // thread2 başlatılır, run() metodu çağrılır
        // İki thread birbirinden bağımsız olarak çalışmaya devam eder, biri bitmeden diğeri de çalışabilir
    }
    
    @Override
    public void run() { // Thread çalıştırıldığında çağrılacak metod
        
        for (int i = 0; i < 10; i++) { // Döngü 10 kez çalışır
            try {
                
                System.out.println(getName() + " calisiyor. i:" + i); // Çalışan thread'in adını ve döngü değerini yazdırır
                int beklemeSuresi = (int) (Math.random() * 2000); // 0 ile 2000 milisaniye arasında rastgele bekleme süresi belirlenir
                Thread.sleep(beklemeSuresi); // Mevcut thread belirtilen süre boyunca beklemeye alınır
                // Bekleyen thread durur ancak diğer thread'ler çalışmaya devam eder
                
            } catch (InterruptedException ex) { // Eğer thread çalışırken kesintiye uğrarsa hata yakalanır
                System.out.println("Thread hatasi! " + ex); // Hata mesajı ekrana yazdırılır
            }
        }        
    }    
}