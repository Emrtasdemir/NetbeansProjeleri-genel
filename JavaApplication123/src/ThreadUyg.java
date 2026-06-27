import java.util.Scanner;

public class ThreadUyg {

    static long genelToplam = 0;
    static final Object kilit = new Object();

    static class GenislikOnceThread extends Thread {
        long altSinir;
        long ustSinir;

        GenislikOnceThread(long altSinir, long ustSinir) {
            this.altSinir = altSinir;
            this.ustSinir = ustSinir;
        }

        public void run() {
            long toplam = 0;

            for (long i = altSinir; i <= ustSinir; i++) {
                toplam = toplam + i;
            }

            synchronized (kilit) {
                genelToplam = genelToplam + toplam;
            }
        }
    }

    static class GenislikOnceKokThread extends Thread {
        int threadSayisi;
        long altSinir;
        long ustSinir;

        GenislikOnceKokThread(int threadSayisi, long altSinir, long ustSinir) {
            this.threadSayisi = threadSayisi;
            this.altSinir = altSinir;
            this.ustSinir = ustSinir;
        }

        public void run() {
            Thread[] cocukThreadler = new Thread[threadSayisi - 1];

            for (int i = 0; i < threadSayisi - 1; i++) {
                cocukThreadler[i] = new GenislikOnceThread(altSinir, ustSinir);
                cocukThreadler[i].start();
            }

            long toplam = 0;

            for (long i = altSinir; i <= ustSinir; i++) {
                toplam = toplam + i;
            }

            synchronized (kilit) {
                genelToplam = genelToplam + toplam;
            }

            for (int i = 0; i < threadSayisi - 1; i++) {
                try {
                    cocukThreadler[i].join();
                } catch (InterruptedException e) {
                    System.out.println("Thread hatasi olustu.");
                }
            }
        }
    }

    static class DerinlikOnceThread extends Thread {
        int no;
        int threadSayisi;
        long altSinir;
        long ustSinir;

        DerinlikOnceThread(int no, int threadSayisi, long altSinir, long ustSinir) {
            this.no = no;
            this.threadSayisi = threadSayisi;
            this.altSinir = altSinir;
            this.ustSinir = ustSinir;
        }

        public void run() {
            DerinlikOnceThread cocuk = null;

            if (no < threadSayisi) {
                cocuk = new DerinlikOnceThread(no + 1, threadSayisi, altSinir, ustSinir);
                cocuk.start();
            }

            long toplam = 0;

            for (long i = altSinir; i <= ustSinir; i++) {
                toplam = toplam + i;
            }

            synchronized (kilit) {
                genelToplam = genelToplam + toplam;
            }

            if (cocuk != null) {
                try {
                    cocuk.join();
                } catch (InterruptedException e) {
                    System.out.println("Thread hatasi olustu.");
                }
            }
        }
    }

    static class HibritDerinlikThread extends Thread {
        int no;
        int bitisNo;
        long altSinir;
        long ustSinir;

        HibritDerinlikThread(int no, int bitisNo, long altSinir, long ustSinir) {
            this.no = no;
            this.bitisNo = bitisNo;
            this.altSinir = altSinir;
            this.ustSinir = ustSinir;
        }

        public void run() {
            HibritDerinlikThread cocuk = null;

            if (no < bitisNo) {
                cocuk = new HibritDerinlikThread(no + 1, bitisNo, altSinir, ustSinir);
                cocuk.start();
            }

            long toplam = 0;

            for (long i = altSinir; i <= ustSinir; i++) {
                toplam = toplam + i;
            }

            synchronized (kilit) {
                genelToplam = genelToplam + toplam;
            }

            if (cocuk != null) {
                try {
                    cocuk.join();
                } catch (InterruptedException e) {
                    System.out.println("Thread hatasi olustu.");
                }
            }
        }
    }

    public static double derinlikOnce(int threadSayisi, long altSinir, long ustSinir) {
        genelToplam = 0;

        long baslangic = System.nanoTime();

        DerinlikOnceThread ilkThread = new DerinlikOnceThread(1, threadSayisi, altSinir, ustSinir);
        ilkThread.start();

        try {
            ilkThread.join();
        } catch (InterruptedException e) {
            System.out.println("Thread hatasi olustu.");
        }

        long bitis = System.nanoTime();

        return (bitis - baslangic) / 1000000.0;
    }

    public static double genislikOnce(int threadSayisi, long altSinir, long ustSinir) {
        genelToplam = 0;

        long baslangic = System.nanoTime();

        GenislikOnceKokThread kokThread = new GenislikOnceKokThread(threadSayisi, altSinir, ustSinir);
        kokThread.start();

        try {
            kokThread.join();
        } catch (InterruptedException e) {
            System.out.println("Thread hatasi olustu.");
        }

        long bitis = System.nanoTime();

        return (bitis - baslangic) / 1000000.0;
    }

    public static double hibrit(int threadSayisi, long altSinir, long ustSinir) {
        genelToplam = 0;

        int grupBoyutu = 4;
        int grupSayisi = (threadSayisi + grupBoyutu - 1) / grupBoyutu;

        Thread[] gruplar = new Thread[grupSayisi];

        long baslangic = System.nanoTime();

        for (int i = 0; i < grupSayisi; i++) {
            int baslangicNo = (i * grupBoyutu) + 1;
            int bitisNo = baslangicNo + grupBoyutu - 1;

            if (bitisNo > threadSayisi) {
                bitisNo = threadSayisi;
            }

            gruplar[i] = new HibritDerinlikThread(baslangicNo, bitisNo, altSinir, ustSinir);
            gruplar[i].start();
        }

        for (int i = 0; i < grupSayisi; i++) {
            try {
                gruplar[i].join();
            } catch (InterruptedException e) {
                System.out.println("Thread hatasi olustu.");
            }
        }

        long bitis = System.nanoTime();

        return (bitis - baslangic) / 1000000.0;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Thread sayisini giriniz: ");
        int threadSayisi = input.nextInt();

        System.out.print("Toplama islemi alt sinirini giriniz: ");
        long altSinir = input.nextLong();

        System.out.print("Toplama islemi ust sinirini giriniz: ");
        long ustSinir = input.nextLong();

        if (threadSayisi <= 0 || altSinir > ustSinir) {
            System.out.println("Hatali giris yaptiniz.");
            input.close();
            return;
        }

        double derinlikOnceSure = derinlikOnce(threadSayisi, altSinir, ustSinir);
        double genislikOnceSure = genislikOnce(threadSayisi, altSinir, ustSinir);
        double hibritSure = hibrit(threadSayisi, altSinir, ustSinir);

        System.out.println();
        System.out.println("----- SONUCLAR -----");
        System.out.println("Derinlik once suresi: " + derinlikOnceSure + " ms");
        System.out.println("Genislik once suresi: " + genislikOnceSure + " ms");
        System.out.println("Hibrit suresi       : " + hibritSure + " ms");

        if (derinlikOnceSure <= genislikOnceSure && derinlikOnceSure <= hibritSure) {
            System.out.println("En hizli yapi: Derinlik once");
        } else if (genislikOnceSure <= derinlikOnceSure && genislikOnceSure <= hibritSure) {
            System.out.println("En hizli yapi: Genislik once");
        } else {
            System.out.println("En hizli yapi: Hibrit");
        }

        input.close();
    }
}

/*
YORUM:

Derinlik önce yönteminde her thread kendisinden sonra bir çocuk thread oluşturur.
Bu nedenle threadler zincir şeklinde ilerler. Bu yapıda threadler birbirine bağlı
olduğu için bazı durumlarda bekleme süresi artabilir.

Genişlik önce yönteminde bir kök thread vardır. Bu kök thread kendi toplama işlemini
yapar ve geriye kalan threadleri peş peşe oluşturur. Bu yüzden genişlik önce yapısı,
threadleri aynı seviyede başlatmaya daha uygundur.

Hibrit yöntemde derinlik önce ve genişlik önce mantığı birlikte kullanılmıştır.
Önce threadler gruplara ayrılır. Gruplar aynı anda başlatılır ve her grup kendi
içinde zincir şeklinde ilerler.

CEVAP:
MIMD mimarisinde birden fazla işlemci veya çekirdek aynı anda farklı işlemleri
çalıştırabildiği için iyi bir yapıda threadlerin birbirini gereksiz yere bekletmemesi
gerekir. Minimum zaman için threadlerin dengeli dağılması ve bekleme süresinin az
olması daha uygundur.

Program sonunda hangi yöntemin süresi daha küçük çıkarsa, bu çalıştırma için minimum
zaman harcayan yöntem o kabul edilir. Sonuç bilgisayarın o anki durumuna, çekirdek
sayısına ve girilen değerlere göre değişebilir.
*/






















