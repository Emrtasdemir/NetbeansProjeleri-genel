/*
 * Bu program, çoklu istemcileri destekleyen bir TCP sunucusudur.
 * Sunucu, belirli bir port numarası üzerinden istemcileri dinler ve bağlantı kabul eder.
 * Her istemci için ayrı bir iş parçacığı (Thread) oluşturularak eşzamanlı bağlantılar desteklenir.
 * İstemciden alınan metin verisini büyük harfe çevirerek geri gönderir.
 *
 * Programın İşleyişi:
 * - Sunucu, belirlenen port numarası (1234) üzerinden bağlantı bekler.
 * - Yeni bir istemci bağlandığında, istemci için bir iş parçacığı oluşturulur.
 * - Bu iş parçacığı istemciden gelen veriyi okuyup büyük harfe çevirerek geri gönderir.
 * - İstemci bağlantıyı kapattığında, ilgili iş parçacığı da sonlanır.
 */
/*
Serverin aynı anda birden çok client ile iletişim kurabilmesi için Thread kullanılmalıdır.
Client tarafında bunun için ekstra bir işlem yapılmasına gerek yoktur.
Birden fazla client uygulaması oluşturulup hepsi de aynı sunucuya ve aynı port numarasına(1234) bağlanabilir
Her bağlanan client için serverSocket.accept() metodu çalışıp bir ClientHandler nesnesi oluşturulur
*/
package tcpserverthread; // Paket tanımlaması

import java.io.*; // Giriş/Çıkış işlemleri için kütüphane
import java.net.*; // Ağ (network) işlemleri için kütüphane
import java.util.Scanner; // Kullanıcıdan veri almak için Scanner sınıfı

public class TCPServerThread {

    private static ServerSocket serverSocket = null; // Sunucu tarafında istemcileri dinleyen ServerSocket nesnesi

    public static void main(String[] args) {
        try {
            serverSocket = new ServerSocket(1234); // 1234 numaralı portta sunucu başlatılır
            System.out.println("Sunucu TCP Socket oluşturuldu. Bağlantı bekleniyor..");

            while (true) { // Sonsuz döngü ile sürekli istemci bağlantıları kabul edilir
                Socket clientSocket = serverSocket.accept(); // Yeni bir istemci bağlandığında socket nesnesi oluşturulur
                System.out.println(clientSocket.toString() + " bağlandı."); // Bağlanan istemci bilgisi ekrana yazdırılır

                ClientHandler handler = new ClientHandler(clientSocket); // ClientHandler sınıfına istemci socketi gönderilir
                handler.start(); // Yeni bir iş parçacığı (thread) başlatılır, run() metodu çağrılır
            }
        } catch (IOException ex) { // Bağlantı hatası durumunda hata mesajı basılır
            System.out.println("Baglanti saglanamadi." + ex.getMessage());
            System.exit(1); // Hata durumunda program kapatılır
        } finally {
            try {
                serverSocket.close(); // Sunucu socketi kapatılır
            } catch (IOException ex) {
                System.out.println("Bağlantı kapatılamadı!" + ex.getMessage()); // Hata mesajı yazdırılır
                System.exit(1);
            }
        }
    }
}

class ClientHandler extends Thread { // Her istemci için ayrı bir iş parçacığı (thread) oluşturmak için Thread sınıfı genişletildi
    private Socket clientSocket; // İstemci bağlantısını tutan socket
    PrintWriter out; // İstemciye veri göndermek için PrintWriter nesnesi
    Scanner input; // İstemciden veri almak için Scanner nesnesi

    public ClientHandler(Socket socket) {
        try {
            clientSocket = socket; // Gelen socket nesnesi kaydedilir
            out = new PrintWriter(clientSocket.getOutputStream(), true); // İstemciye veri göndermek için akış oluşturulur
            input = new Scanner(clientSocket.getInputStream()); // İstemciden veri almak için akış oluşturulur
        } catch (IOException ex) {
            System.out.println("Bağlantı hatasi!" + ex.getMessage()); // Hata mesajı yazdırılır
        }
    }

    @Override
    public void run() { // Thread çalıştırıldığında çalışacak metod
        String gelenVeri;
        do {
            gelenVeri = input.nextLine(); // İstemciden gelen veri okunur          
            System.out.println(gelenVeri); // Gelen veri ekrana yazdırılır
            out.println(gelenVeri.toUpperCase()); // Gelen veri büyük harfe çevrilerek istemciye geri gönderilir
        } while (true); // Sonsuz döngü, istemci bağlantıyı kapatana kadar devam eder
        
		if (clientSocket != null) { // Eğer istemci socketi açık ise
            try {
                System.out.println("Baglanti kapatiliyor.."); // Bağlantı kapanıyor mesajı yazdırılır
                clientSocket.close(); // Socket kapatılır
            } catch (IOException ex) {
                System.out.println("Bağlantı kapatilamadi!" + ex.getMessage()); // Hata mesajı yazdırılır
            }
        }
    }
}
