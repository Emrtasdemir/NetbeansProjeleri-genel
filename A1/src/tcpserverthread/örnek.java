/*Aşağıdaki gereksinimleri karşılayan bir Java programı yazın:

İki farklı thread oluşturun:
ThreadHarfler: 'A' harfinden başlayarak J harfine kadar ekrana yazdırsın.
ThreadRakamlar: 1’den 10’a kadar rakamları ekrana yazdırsın.
Thread'ler aynı anda çalışsın ve ekrana rastgele sırayla veri yazdırsın.
Thread'lerin her yazdırma işlemi arasında rastgele (500-1500ms) beklemesini sağlayın.
Runnable arayüzünü kullanarak implementasyon yapın.*/

class ThreadHarfler implements Runnable {
    @Override
    public void run() {
        for (char harf = 'A'; harf <= 'J'; harf++) {
            System.out.println("Harf: " + harf);
            try {
                Thread.sleep((int) (Math.random() * 1000) + 500); // 500-1500ms arası bekleme
            } catch (InterruptedException ex) {
                System.out.println("Thread hatası: " + ex);
            }
        }
    }
}

class ThreadRakamlar implements Runnable {
    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("Rakam: " + i);
            try {
                Thread.sleep((int) (Math.random() * 1000) + 500); // 500-1500ms arası bekleme
            } catch (InterruptedException ex) {
                System.out.println("Thread hatası: " + ex);
            }
        }
    }
}

public class ThreadOrnek3 {
    public static void main(String[] args) {
        Thread t1 = new Thread(new ThreadHarfler());
        Thread t2 = new Thread(new ThreadRakamlar());

        t1.start();
        t2.start();
    }
}


//soru2
/*Aşağıdaki gereksinimleri karşılayan çok iş parçacıklı (multi-threading) bir Java programı yazın:

Üç farklı thread oluşturun:
ThreadHarfler: 'A' harfinden başlayarak J harfine kadar ekrana yazdırsın.
ThreadRakamlar: 1’den 10’a kadar rakamları ekrana yazdırsın.
ThreadZaman: Her 2 saniyede bir sistem saatini ekrana yazdırsın.
ThreadHarfler ve ThreadRakamlar sırayla çalışsın: Önce bir harf yazdırılsın, sonra bir rakam. (Senkrone edilmelidir!)
ThreadZaman bağımsız çalışsın ve her 2 saniyede bir saat bilgisini yazdırsın.
Runnable arayüzünü kullanarak implementasyon yapın ve senkronizasyon için wait-notify mekanizmasını kullanın.*/

class PaylasilanKaynak {
    private boolean harfSirasi = true; // İlk olarak harf yazdırılacak

    public synchronized void harfYazdir(char harf) {
        while (!harfSirasi) { // Eğer sıra harfte değilse bekle
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("Harf: " + harf);
        harfSirasi = false; // Şimdi rakam sırası
        notify(); // Rakam thread’ini uyandır
    }

    public synchronized void rakamYazdir(int sayi) {
        while (harfSirasi) { // Eğer sıra rakamda değilse bekle
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("Rakam: " + sayi);
        harfSirasi = true; // Şimdi harf sırası
        notify(); // Harf thread’ini uyandır
    }
}

class ThreadHarfler implements Runnable {
    private final PaylasilanKaynak kaynak;

    public ThreadHarfler(PaylasilanKaynak kaynak) {
        this.kaynak = kaynak;
    }

    @Override
    public void run() {
        for (char harf = 'A'; harf <= 'J'; harf++) {
            kaynak.harfYazdir(harf);
            try {
                Thread.sleep((int) (Math.random() * 1000) + 500);
            } catch (InterruptedException ex) {
                ex.printStackTrace();
            }
        }
    }
}

class ThreadRakamlar implements Runnable {
    private final PaylasilanKaynak kaynak;

    public ThreadRakamlar(PaylasilanKaynak kaynak) {
        this.kaynak = kaynak;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            kaynak.rakamYazdir(i);
            try {
                Thread.sleep((int) (Math.random() * 1000) + 500);
            } catch (InterruptedException ex) {
                ex.printStackTrace();
            }
        }
    }
}

class ThreadZaman implements Runnable {
    @Override
    public void run() {
        while (true) {
            System.out.println("Saat: " + java.time.LocalTime.now());
            try {
                Thread.sleep(2000); // 2 saniyede bir çalış
            } catch (InterruptedException ex) {
                ex.printStackTrace();
            }
        }
    }
}

public class ThreadOrnek4 {
    public static void main(String[] args) {
        PaylasilanKaynak kaynak = new PaylasilanKaynak();

        Thread t1 = new Thread(new ThreadHarfler(kaynak));
        Thread t2 = new Thread(new ThreadRakamlar(kaynak));
        Thread t3 = new Thread(new ThreadZaman());

        t1.start();
        t2.start();
        t3.start();
    }
}
