import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.net.*;

public class FileClient extends JFrame {
    private JTextField ipField, portField, downloadField;
    private JButton connectButton, sendButton, downloadButton, exitButton;
    private Socket socket;
    private DataInputStream dis;
    private DataOutputStream dos;

    public FileClient() {
        setTitle("TCP Dosya İstemcisi");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(6, 1));

        ipField = new JTextField("127.0.0.1");
        portField = new JTextField("5000");
        connectButton = new JButton("Bağlan");

        sendButton = new JButton("Gönder");
        sendButton.setEnabled(false);

        downloadField = new JTextField();
        downloadButton = new JButton("İndir");
        downloadButton.setEnabled(false);

        exitButton = new JButton("ÇIKIŞ");
        exitButton.setEnabled(false);

        add(new JLabel("Sunucu IP:"));
        add(ipField);
        add(new JLabel("Port:"));
        add(portField);
        add(connectButton);
        add(sendButton);
        add(new JLabel("İndirilecek Dosya Adı:"));
        add(downloadField);
        add(downloadButton);
        add(exitButton);

        connectButton.addActionListener(e -> connect());
        sendButton.addActionListener(e -> sendFile());
        downloadButton.addActionListener(e -> downloadFile());
        exitButton.addActionListener(e -> exitConnection());

        setVisible(true);
    }

    private void connect() {
        try {
            socket = new Socket(ipField.getText(), Integer.parseInt(portField.getText()));
            dis = new DataInputStream(socket.getInputStream());
            dos = new DataOutputStream(socket.getOutputStream());
            JOptionPane.showMessageDialog(this, "Bağlantı başarılı.");
            sendButton.setEnabled(true);
            downloadButton.setEnabled(true);
            exitButton.setEnabled(true);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Bağlantı hatası: " + ex.getMessage());
        }
    }

    private void sendFile() {
        JFileChooser chooser = new JFileChooser();
        int result = chooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            try {
                dos.writeUTF("UPLOAD");
                dos.writeUTF(file.getName());
                dos.writeLong(file.length());

                try (FileInputStream fis = new FileInputStream(file)) {
                    byte[] buffer = new byte[4096];
                    int read;
                    while ((read = fis.read(buffer)) > 0) {
                        dos.write(buffer, 0, read);
                    }
                }

                String response = dis.readUTF();
                if (response.equals("UPLOAD_OK")) {
                    JOptionPane.showMessageDialog(this, "Dosya gönderildi.");
                }

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private void downloadFile() {
        try {
            String fileName = downloadField.getText();
            dos.writeUTF("DOWNLOAD");
            dos.writeUTF(fileName);

            String response = dis.readUTF();
            if (response.equals("FOUND")) {
                long fileSize = dis.readLong();
                File outFile = new File("client_downloads");
                outFile.mkdirs();
                File file = new File(outFile, fileName);
                try (FileOutputStream fos = new FileOutputStream(file)) {
                    byte[] buffer = new byte[4096];
                    int read;
                    long totalRead = 0;
                    while (totalRead < fileSize &&
                           (read = dis.read(buffer, 0, (int)Math.min(buffer.length, fileSize - totalRead))) > 0) {
                        fos.write(buffer, 0, read);
                        totalRead += read;
                    }
                }
                JOptionPane.showMessageDialog(this, "Dosya indirildi: " + file.getAbsolutePath());
            } else {
                JOptionPane.showMessageDialog(this, "Dosya bulunamadı.");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void exitConnection() {
        try {
            dos.writeUTF("EXIT");
            socket.close();
            sendButton.setEnabled(false);
            downloadButton.setEnabled(false);
            exitButton.setEnabled(false);
            JOptionPane.showMessageDialog(this, "Bağlantı kapatıldı.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new FileClient();
    }
}
