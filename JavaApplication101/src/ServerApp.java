import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.net.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ServerApp {
    // grafik arayüzü tanımlanıyor
    private JFrame pencere;
    private JTextArea mesajAlani; 
    private JButton baslatButonu; 
    private JTextField portNo; 
    private ServerSocket sunucuSoketi; 

    public ServerApp() {
        // pencere oluşturuluyor
        pencere = new JFrame("Sunucu");
        pencere.setSize(400, 400);
        pencere.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new BorderLayout());//ana panel
        
        mesajAlani = new JTextArea();//sohbet alani
        mesajAlani.setEditable(false);
        JScrollPane kaydirmaCubugu = new JScrollPane(mesajAlani);

        // üst panel
        JPanel ustPanel = new JPanel();
        ustPanel.add(new JLabel("Port: "));
        portNo = new JTextField("1313", 5);
        ustPanel.add(portNo);

        baslatButonu = new JButton("Başlat");
        ustPanel.add(baslatButonu);

        panel.add(ustPanel, BorderLayout.NORTH);
        panel.add(kaydirmaCubugu, BorderLayout.CENTER);

        pencere.add(panel);
        pencere.setVisible(true);

        baslatButonu.addActionListener(e -> sunucuyuBaslat());
    }

    private void sunucuyuBaslat() {
        try {
            int port = Integer.parseInt(portNo.getText());
            sunucuSoketi = new ServerSocket(port); //port üzerinden sunucuyu başlat
            mesajEkle("Sunucu başlatıldı. Port: " + port);

            // yeni istemcileri dinleyen iş parçacığı oluştur
            new Thread(() -> {
                while (true) {
                    try {
                        Socket socket = sunucuSoketi.accept(); // yeni istemci bağlanınca kabul et
                        mesajEkle("Yeni istemci bağlandı: " + socket.getInetAddress());
                        new IstemciYoneticisi(socket).start(); // istemciyi yönetmesi için yeni iş parçacığı başlat
                    } catch (IOException ex) {
                        mesajEkle("Bağlantı kabul edilirken hata oluştu.");
                    }
                }
            }).start();
        } catch (IOException | NumberFormatException e) {
            mesajEkle("Sunucu başlatılamadı: " + e.getMessage());
        }
    }

   
    private void mesajEkle(String mesaj) { 
        String zaman = new SimpleDateFormat("HH:mm:ss").format(new Date());// mesaj alanına zaman ekliyor
        mesajAlani.append("[" + zaman + "] " + mesaj + "\n");
    }

    class IstemciYoneticisi extends Thread { //istemciyi yöneten iç sınıf oluştu
        private Socket socket;

        public IstemciYoneticisi(Socket soket) {
            this.socket = soket;
        }

        public void run() {
            try {
                BufferedReader okuyucu = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                String mesaj;
                while ((mesaj = okuyucu.readLine()) != null) {
                    mesajEkle("İstemciden gelen mesaj: " + mesaj);
                }
                socket.close(); 
            } catch (IOException e) {
                mesajEkle("İstemci bağlantısında hata oluştu.");
            }
        }
    }

    public static void main(String[] args) {
        new ServerApp(); 
        
    }
}
