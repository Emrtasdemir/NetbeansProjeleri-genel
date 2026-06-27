// Gerekli WebSocket kütüphanelerini içe aktarıyoruz
import jakarta.websocket.OnClose;             // WebSocket bağlantısı kapandığında çağrılacak metodu belirtmek için
import jakarta.websocket.OnError;             // WebSocket bağlantısında hata oluştuğunda çağrılacak metodu belirtmek için
import jakarta.websocket.OnMessage;           // İstemciden mesaj alındığında çağrılacak metodu belirtmek için
import jakarta.websocket.OnOpen;              // WebSocket bağlantısı açıldığında çağrılacak metodu belirtmek için
import jakarta.websocket.Session;             // WebSocket oturumlarını temsil eder
import jakarta.websocket.server.ServerEndpoint; // Bu sınıfın bir WebSocket sunucusu olduğunu belirtmek için kullanılır
import java.io.IOException;                   // Giriş/Çıkış hatalarını yakalamak için kullanılır

// WebSocket sunucusunun "/chat" endpoint’inde hizmet vereceğini belirtiyoruz
@ServerEndpoint("/chat")
public class ChatServer {

    // Bir istemci sunucuya bağlandığında çalışır
    @OnOpen
    public void onOpen(Session session) {
        System.out.println("Baglanti acildi." + session.getId()); // Bağlantı açıldığında oturum ID'sini yazdırıyoruz
    }

    // Sunucu bir istemciden mesaj aldığında çalışır
    @OnMessage
    public void onMessage(String mesaj, Session session) throws IOException {
        System.out.println("Gelen mesaj:" + mesaj); // Konsola gelen mesajı yazdırıyoruz

        // Eğer sadece mesajı gönderen istemciye cevap vermek isteseydik:
        // session.getBasicRemote().sendText(mesaj.toUpperCase()); // Mesajı büyük harfle geri gönder

        // Tüm açık oturumlara (istemcilere) mesajı yayınlamak için:
        for (Session s : session.getOpenSessions()) { // Tüm açık oturumlar arasında döngü
            if (s.isOpen()) { // Oturum hala açıksa
                // Mesajı tüm açık istemcilere göndermek için (mesajı gönderenin ID'siyle birlikte)
                s.getAsyncRemote().sendText(session.getId() + ":" + mesaj.toUpperCase());
            }
        }
    }

    // Bir istemci bağlantıyı kapattığında çalışır
    @OnClose
    public void onClose(Session session) {
        System.out.println("Baglanti kapandi." + session.getId()); // Oturum kapandığında ID'sini yazdırıyoruz
    }

    // WebSocket bağlantısında bir hata oluştuğunda çalışır
    @OnError
    public void onError(Session session, Throwable throwable) {
        System.out.println("Baglanti hatasi." + session.getId()); // Hata olduğunda oturum ID'sini yazdırıyoruz
        // throwable.printStackTrace(); // İsteğe bağlı: Hata detaylarını yazdırmak için (debug amaçlı)
    }

}

