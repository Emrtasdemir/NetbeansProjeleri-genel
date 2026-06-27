import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.net.*;

public class ClientApp {
    // grafik arayüzü tanımlanıyor
    private JFrame pencere;
    private JTextField mesajKutusu, ipAdresi, portNo;
    private JTextArea sohbetKutusu;
    private JButton baglanButonu, gonderButonu;
    private Socket socket; 
    private PrintWriter yazici; 

    public ClientApp() {
        // pencere oluşturuluyor ve özellikler ayarlanıyor
        pencere = new JFrame("İstemci");
        pencere.setSize(400, 400);
        pencere.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel panel = new JPanel(new BorderLayout());// ana panel
             
        sohbetKutusu = new JTextArea();// sohbet ekranı 
        sohbetKutusu.setEditable(false);
        JScrollPane kaydirmaCubugu = new JScrollPane(sohbetKutusu);

        // üst panel
        JPanel ustPanel = new JPanel();
        ustPanel.add(new JLabel("IP: "));
        ipAdresi = new JTextField("localhost", 10); // localhost atandı
        ustPanel.add(ipAdresi);

        ustPanel.add(new JLabel("Port: "));
        portNo = new JTextField("1313", 5); //port atandı
        ustPanel.add(portNo);

        baglanButonu = new JButton("Bağlan"); 
        ustPanel.add(baglanButonu);

        panel.add(ustPanel, BorderLayout.NORTH);
        panel.add(kaydirmaCubugu, BorderLayout.CENTER);

        // alt panel
        JPanel altPanel = new JPanel();
        mesajKutusu = new JTextField(20);
        altPanel.add(mesajKutusu);
        gonderButonu = new JButton("Gönder");
        altPanel.add(gonderButonu);

        panel.add(altPanel, BorderLayout.SOUTH);
        pencere.add(panel);
        pencere.setVisible(true);

        baglanButonu.addActionListener(e -> sunucuyaBaglan());
        gonderButonu.addActionListener(e -> mesajGonder());
    }

    private void sunucuyaBaglan() {
        try {
            String ip = ipAdresi.getText();
            int port = Integer.parseInt(portNo.getText());
            socket = new Socket(ip, port); // sunucuya bağlanıyor
            yazici = new PrintWriter(socket.getOutputStream(), true); // mesaj gönderme işlemi
            sohbetKutusu.append("Bağlantı başarılı!\n"); 
        } catch (IOException e) {
            sohbetKutusu.append("Bağlantı hatası: " + e.getMessage() + "\n");
        }
    }

    private void mesajGonder() {
        if (socket != null && yazici != null) {
            String mesaj = mesajKutusu.getText();//mesajı oluştur
            yazici.println(mesaj); // mesajı sunucuya gönder
            sohbetKutusu.append("Ben: " + mesaj + "\n"); 
            mesajKutusu.setText("");//temizleme
        }
    }

    public static void main(String[] args) {
        new ClientApp(); 
    }
}
