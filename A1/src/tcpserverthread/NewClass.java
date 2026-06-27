//chatServer java kodu 
import jakarta.websocket.OnClose;
import jakarta.websocket.OnError;
import jakarta.websocket.OnMessage;
import jakarta.websocket.OnOpen;
import jakarta.websocket.Session;
import jakarta.websocket.server.ServerEndpoint;
import java.io.IOException;

@ServerEndpoint("/chat")
public class ChatServer {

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

//DuyuruSocket.java kodu
import jakarta.websocket.server.ServerEndpoint;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import jakarta.websocket.OnClose;
import jakarta.websocket.OnError;
import jakarta.websocket.OnMessage;
import jakarta.websocket.OnOpen;
import jakarta.websocket.Session;
import jakarta.websocket.server.ServerEndpoint;
import java.io.IOException;

@ServerEndpoint("/duyuru")
public class DuyuruSocket {
       @OnOpen
    public void onOpen(Session session) {
        System.out.println("Baglanti acildi." + session.getId());
    }

    @OnMessage
    public void onMessage(String mesaj, Session session) throws IOException {
        System.out.println("Gelen mesaj:" + mesaj);
//Tüm açık clientlara gönderilecekse:       
        for (Session s : session.getOpenSessions()) {
            if (s.isOpen()) {
                s.getAsyncRemote().sendText(mesaj);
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

//SiparisSocekt.java kodu
import jakarta.websocket.server.ServerEndpoint;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import jakarta.websocket.OnClose;
import jakarta.websocket.OnError;
import jakarta.websocket.OnMessage;
import jakarta.websocket.OnOpen;
import jakarta.websocket.Session;
import jakarta.websocket.server.ServerEndpoint;
import java.io.IOException;

@ServerEndpoint("/siparis")
public class SiparisSocket {
       @OnOpen
    public void onOpen(Session session) {
        System.out.println("Baglanti acildi." + session.getId());
    }

    @OnMessage
    public void onMessage(String mesaj, Session session) throws IOException {
        System.out.println("Gelen mesaj:" + mesaj);
//Tüm açık clientlara gönderilecekse:       
        for (Session s : session.getOpenSessions()) {
            if (s.isOpen()) {
                s.getAsyncRemote().sendText(mesaj);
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

//Chat.html kodu
<!DOCTYPE html>
<!--
Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Html.html to edit this template
-->
<html>
    <head>
    <title>TODO supply a title</title>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
</head>
<body>
    <h2>Web Socket Uygulaması</h2>
<div>
    <input type="text" id="txtMesaj">
        <button onclick="mesajGonder()">Gönder</button>
        
        <div id="divMesaj" style="border-style: solid">
            Chatbox
        </div>
        <br>
        <br>
        <div id="divDuyuru" style="border-style: solid">
            Duyurular
        </div>
</div>
<script>
    let socket=new WebSocket("ws://localhost:4949/WebSocket1/chat");
    
    socket.onopen=function(e){
        console.log("Web Socket sunucuya baglandi.");        
    };
    socket.onmessage=function(e){
        console.log("Sunucu:",e.data);
       const mesajContainer= document.getElementById("divMesaj");
       //mesajContainer.textContent=e.data;
       const yeniMesajDiv=document.createElement("div");
       yeniMesajDiv.textContent=e.data;
       mesajContainer.appendChild(yeniMesajDiv);
    };
    socket.onclose=function(e){
        console.log("Baglanti kapatildi");
    };
    
    function mesajGonder(){
        const mesaj=document.getElementById('txtMesaj').value;
        socket.send(mesaj);
    }
    
</script>
<script>
    let socketDuyuru=new WebSocket("ws://localhost:4949/WebSocket1/duyuru");
    
    socketDuyuru.onopen=function(e){
        console.log("Web Socket sunucuya baglandi.");        
    };
    socketDuyuru.onmessage=function(e){
        console.log("Sunucu:",e.data);
       const mesajContainer= document.getElementById("divDuyuru");
       //mesajContainer.textContent=e.data;
       const yeniMesajDiv=document.createElement("div");
       yeniMesajDiv.textContent=e.data;
       mesajContainer.appendChild(yeniMesajDiv);
    };
    socketDuyuru.onclose=function(e){
        console.log("Baglanti kapatildi");
    };
    
</script>    


    
</body>
</html>

//tomcat kullanarak bir web socket uygulaması yapıyorum java kodalrım bu şekilde örnek olarak basit bir html kodu da attım
//bilgin olsun diye duyuru sipariş ve sipariş listesi adında 3 html sayfası daha var 
//1.bir kargo frması için anlık kargo durum takibi uygulaması websocket kullanılarak yapılacaktır
//kurye ekrnaında her kargo için takip no kargo şube no kargo duurmu yolda dagııtmda teslime dildi şkelinde 3 secenek 
//bilgileri girilip kaydet tusuna tıklandııgnda web socket sunucusuna iletilmelidir
//2.kargo yönetim ekranında kuryenın kaydettiği biligler ise liste şeklinde anlık gösterilmeli listede her kargonun 
//takip no şube adı ve kargo durumu biligisi bulunmalı
//yönetim ekrnaında listedeki her kargo için bildirim tarihi ve saatide göster toplam kargo sayısınıda göster