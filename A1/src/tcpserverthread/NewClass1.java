import jakarta.websocket.OnClose;
import jakarta.websocket.OnError;
import jakarta.websocket.OnOpen;
import jakarta.websocket.Session;
import jakarta.websocket.server.ServerEndpoint;

import java.io.IOException;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

@ServerEndpoint("/takip")
public class KullaniciTakip {

    // Bağlı tüm kullanıcıları saklayan thread-safe bir liste
    private static final Set<Session> kullanicilar = new CopyOnWriteArraySet<>();

    @OnOpen
    public void onOpen(Session session) throws IOException {
        kullanicilar.add(session);
        System.out.println("Yeni kullanıcı bağlandı: " + session.getId());
        herkeseGonder("Kullanıcı girişi: " + session.getId() + " | Toplam kullanıcı: " + kullanicilar.size());
    }

    @OnClose
    public void onClose(Session session) throws IOException {
        kullanicilar.remove(session);
        System.out.println("Kullanıcı ayrıldı: " + session.getId());
        herkeseGonder("Kullanıcı ayrıldı: " + session.getId() + " | Kalan kullanıcı: " + kullanicilar.size());
    }

    @OnError
    public void onError(Session session, Throwable throwable) {
        System.out.println("Hata oluştu! Kullanıcı: " + session.getId());
        throwable.printStackTrace();
    }

    // Tüm bağlı istemcilere mesaj gönderir
    private void herkeseGonder(String mesaj) throws IOException {
        for (Session s : kullanicilar) {
            if (s.isOpen()) {
                s.getAsyncRemote().sendText(mesaj);
            }
        }
    }
}


//bildiirm servisi
import jakarta.websocket.OnClose;
import jakarta.websocket.OnError;
import jakarta.websocket.OnOpen;
import jakarta.websocket.Session;
import jakarta.websocket.server.ServerEndpoint;

import java.io.IOException;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

@ServerEndpoint("/bildirim")
public class BildirimServisi {

    // Tüm bağlı istemciler
    private static final Set<Session> istemciler = new CopyOnWriteArraySet<>();

    @OnOpen
    public void onOpen(Session session) {
        istemciler.add(session);
        System.out.println("İstemci bağlandı: " + session.getId());
    }

    @OnClose
    public void onClose(Session session) {
        istemciler.remove(session);
        System.out.println("İstemci ayrıldı: " + session.getId());
    }

    @OnError
    public void onError(Session session, Throwable throwable) {
        System.out.println("Hata oluştu: " + session.getId());
        throwable.printStackTrace();
    }

    // Bu metod dışarıdan (örneğin bir HTTP servisten) çağrılabilir
    public static void bildirimGonder(String mesaj) {
        for (Session session : istemciler) {
            if (session.isOpen()) {
                session.getAsyncRemote().sendText("[BILDIRIM] " + mesaj);
            }
        }
        System.out.println("Bildirim gönderildi: " + mesaj);
    }
}

