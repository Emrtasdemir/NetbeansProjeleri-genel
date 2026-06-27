import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.net.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ClientApp {
    private JFrame frame;
    private JTextField messageField, ipField, portField;
    private JTextArea chatArea;
    private JButton connectButton, sendButton;
    private Socket socket;
    private PrintWriter writer;
    
    public ClientApp() {
        frame = new JFrame("İstemci");
        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        JPanel panel = new JPanel(new BorderLayout());
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(chatArea);
        
        JPanel topPanel = new JPanel();
        topPanel.add(new JLabel("IP: "));
        ipField = new JTextField("localhost", 10);
        topPanel.add(ipField);
        
        topPanel.add(new JLabel("Port: "));
        
        portField = new JTextField("5000", 5);
        topPanel.add(portField);
        
        connectButton = new JButton("Bağlan");
        topPanel.add(connectButton);
        
        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        
        JPanel bottomPanel = new JPanel();
        messageField = new JTextField(20);
        bottomPanel.add(messageField);
        sendButton = new JButton("Gönder");
        bottomPanel.add(sendButton);
        
        panel.add(bottomPanel, BorderLayout.SOUTH);
        
        frame.add(panel);
        frame.setVisible(true);
        
        connectButton.addActionListener(e -> connectToServer());
        sendButton.addActionListener(e -> sendMessage());
    }
    
    private void connectToServer() {
        try {
            String ip = ipField.getText();
            int port = Integer.parseInt(portField.getText());
            socket = new Socket(ip, port);
            writer = new PrintWriter(socket.getOutputStream(), true);
            chatArea.append("Bağlantı başarılı!\n");
        } catch (IOException e) {
            chatArea.append("Bağlantı hatası: " + e.getMessage() + "\n");
        }
    }
    
    private void sendMessage() {
        if (socket != null && writer != null) {
            String message = messageField.getText();
            writer.println(message);
            chatArea.append("Ben: " + message + "\n");
            messageField.setText("");
        }
    }
    
    public static void main(String[] args) {
        new ClientApp();
    }
}