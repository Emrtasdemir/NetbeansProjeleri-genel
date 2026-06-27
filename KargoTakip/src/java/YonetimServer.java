import jakarta.websocket.OnClose;
import jakarta.websocket.OnError;
import jakarta.websocket.OnMessage;
import jakarta.websocket.OnOpen;
import jakarta.websocket.Session;
import jakarta.websocket.server.ServerEndpoint;
import java.io.IOException;

@ServerEndpoint("/yonetim")
public class YonetimServer {

    @OnOpen
    public void onOpen(Session session) {
        System.out.println("Baglanti acildi." + session.getId());
    }

    @OnMessage
    public void onMessage(String mesaj, Session session) throws IOException {
        System.out.println("Gelen mesaj:" + mesaj);
//Sadece ilgili clienta mesaj gönderilecekse:        
        //session.getBasicRemote().sendText(mesaj.toUpperCase());
//Tüm açık clientlara gönderilecekse:       
        for (Session s : session.getOpenSessions()) {
            if (s.isOpen()) {
                s.getAsyncRemote().sendText(session.getId() + ":" + mesaj.toUpperCase());
            }
        };
    }

    @OnClose
    public void onClose(Session session) {
        System.out.println("Baglanti kapandi." + session.getId());
    }
    
    @OnError
    public void onError(Session session,Throwable throwable){
        System.out.println("Baglanti hatasi."+session.getId());
    }

}