import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.net.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ServerApp {
    private JFrame frame;
    private JTextArea logArea;
    private JButton startButton;
    private JTextField portField;
    private ServerSocket serverSocket;
    
    public ServerApp() {
        frame = new JFrame("Sunucu");
        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        
        logArea = new JTextArea();
        logArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(logArea);
        
        JPanel topPanel = new JPanel();
        topPanel.add(new JLabel("Port: "));
        portField = new JTextField("5000", 5);
        topPanel.add(portField);
        
        startButton = new JButton("Başlat");
        topPanel.add(startButton);
        
        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        frame.add(panel);
        frame.setVisible(true);
        
        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                startServer();
            }
        });
    }
    
    private void startServer() {
        try {
            int port = Integer.parseInt(portField.getText());
            serverSocket = new ServerSocket(port);
            log("Sunucu başlatıldı. Port: " + port);
            
            new Thread(() -> {
                while (true) {
                    try {
                        Socket clientSocket = serverSocket.accept();
                        log("Yeni istemci bağlandı: " + clientSocket.getInetAddress());
                        new ClientHandler(clientSocket).start();
                    } catch (IOException ex) {
                        log("Bağlantı kabul edilirken hata oluştu.");
                    }
                }
            }).start();
        } catch (IOException | NumberFormatException e) {
            log("Sunucu başlatılamadı: " + e.getMessage());
        }
    }
    
    private void log(String message) {
        String timestamp = new SimpleDateFormat("HH:mm:ss").format(new Date());
        logArea.append("[" + timestamp + "] " + message + "\n");
    }
    
    class ClientHandler extends Thread {
        private Socket clientSocket;
        
        public ClientHandler(Socket socket) {
            this.clientSocket = socket;
        }
        
        public void run() {
            try {
                BufferedReader reader = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                String message;
                while ((message = reader.readLine()) != null) {
                    log("İstemciden gelen mesaj: " + message);
                }
                clientSocket.close();
            } catch (IOException e) {
                log("İstemci bağlantısında hata oluştu.");
            }
        }
    }
    
    public static void main(String[] args) {
        new ServerApp();
    }
}
