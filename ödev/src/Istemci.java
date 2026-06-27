/*tcp programlama kullanarak istemci sunucu mesajlaşması birden fazla
istemci aynı anda sunucuya baglanacak yani 2 client olacak mesajı tum
istemciler görmelidir her baglanan sunucu bir listede tutulmalı
bağlanırken bir defa isim alınacak her mesajda isim bilgisi gorunecek kullanıcı adı 
ve saatle ekranda gozukeccek exit mesajı geldiğinde bu istemci baglantıyı kesecek ve
mesaj gonderılmeyecek*/


import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Istemci {
    private static final String SUNUCU = "localhost";
    private static final int PORT = 1515;

    public static void main(String[] args) {
        try {
            Socket soket = new Socket(SUNUCU, PORT);
            PrintWriter yazici = new PrintWriter(soket.getOutputStream(), true);
            BufferedReader okuyucu = new BufferedReader(new InputStreamReader(soket.getInputStream()));
            Scanner tarayici = new Scanner(System.in);

            // Kullanıcı adı al
            System.out.print("Kullanıcı adınızı girin: ");
            String kullaniciAdi = tarayici.nextLine();
            yazici.println(kullaniciAdi); // Sunucuya kullanıcı adını gönder

            // Sunucudan mesajları almak için yeni bir thread başlat
            new Thread(() -> {
                try {
                    String mesaj;
                    while ((mesaj = okuyucu.readLine()) != null) {
                        System.out.println(mesaj); // Sunucudan gelen mesajları ekrana yazdır
                    }
                } catch (IOException e) {
                    System.out.println("Sunucu bağlantısı kesildi!");
                }
            }).start();

            // Kullanıcıdan mesaj al ve sunucuya gönder
            String mesaj;
            while ((mesaj = tarayici.nextLine()) != null) {
                if (mesaj.equalsIgnoreCase("exit")) {
                    yazici.println(mesaj); // "exit" mesajı gönder
                    break;
                }
                yazici.println(mesaj); // Mesajı sunucuya gönder
            }

            soket.close(); // Bağlantıyı kapat

        } catch (IOException e) {
            System.out.println("Bağlantı hatası: " + e.getMessage());
        }
    }
}
