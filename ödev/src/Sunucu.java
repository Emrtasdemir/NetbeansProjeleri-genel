import java.io.*;
import java.net.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Sunucu {
    private static final int PORT = 1515;
    private static Set<PrintWriter> istemciler = Collections.synchronizedSet(new HashSet<>());
    private static Set<String> kullaniciAdlari = Collections.synchronizedSet(new HashSet<>());
    private static final DateTimeFormatter saatFormat = DateTimeFormatter.ofPattern("HH:mm");

    public static void main(String[] args) {
        try (ServerSocket sunucu = new ServerSocket(PORT)) {
            System.out.println("Sunucu başlatıldı, port: " + PORT);

            while (true) {
                Socket istemci = sunucu.accept();
                System.out.println("Yeni bağlantı: " + istemci.getInetAddress());

                new Thread(new IstemciHandler(istemci)).start();
            }
        } catch (IOException e) {
            System.out.println("Sunucu başlatılamadı: " + e.getMessage());
        }
    }

    // Mesajları tüm istemcilere gönderen yardımcı fonksiyon
    private static void mesajGonder(String mesaj) {
        synchronized (istemciler) {
            System.out.println("Sunucu: " + mesaj); // Sunucu mesajları ekrana yazacak
            for (PrintWriter yazici : istemciler) {
                yazici.println(mesaj);
            }
        }
    }

    // İstemciyi yöneten iç sınıf
    private static class IstemciHandler implements Runnable {
        private Socket istemci;
        private PrintWriter yazici;
        private String kullaniciAdi;

        public IstemciHandler(Socket istemci) {
            this.istemci = istemci;
        }

        @Override
        public void run() {
            try (
                BufferedReader okuyucu = new BufferedReader(new InputStreamReader(istemci.getInputStream()));
                PrintWriter yazici = new PrintWriter(istemci.getOutputStream(), true)
            ) {
                this.yazici = yazici;

                // Kullanıcı adı al
                kullaniciAdi = okuyucu.readLine();
                if (kullaniciAdi == null || kullaniciAdi.trim().isEmpty()) {
                    istemci.close();
                    return;
                }

                synchronized (kullaniciAdlari) {
                    kullaniciAdlari.add(kullaniciAdi);
                }
                synchronized (istemciler) {
                    istemciler.add(yazici);
                }

                // Katılım mesajı gönder
                String saat = LocalTime.now().format(saatFormat);
                mesajGonder(saat + " " + kullaniciAdi + " sohbete katıldı!");

                // İstemciden mesajları al ve ilet
                String mesaj;
                while ((mesaj = okuyucu.readLine()) != null) {
                    if (mesaj.equalsIgnoreCase("exit")) {
                        break;
                    }
                    String guncelSaat = LocalTime.now().format(saatFormat);
                    mesajGonder(guncelSaat + " " + kullaniciAdi + ": " + mesaj);
                }

                // Çıkış işlemi
                synchronized (istemciler) {
                    istemciler.remove(yazici);
                }
                synchronized (kullaniciAdlari) {
                    kullaniciAdlari.remove(kullaniciAdi);
                }
                mesajGonder(saat + " " + kullaniciAdi + " sohbeti terk etti.");

            } catch (IOException e) {
                System.out.println("Bağlantı hatası: " + e.getMessage());
            } finally {
                try {
                    istemci.close();
                } catch (IOException e) {
                    System.out.println("Soket kapatılamadı: " + e.getMessage());
                }
            }
        }
    }
}



