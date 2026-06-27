import java.io.*;
import java.net.*;
import java.util.concurrent.*;

public class FileServer {
    private static final int PORT = 5000;
    private static final String FILE_DIR = "server_files";

    public static void main(String[] args) {
        new File(FILE_DIR).mkdirs(); // klasör oluştur
        ExecutorService pool = Executors.newCachedThreadPool();

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Sunucu başlatıldı. Port: " + PORT);

            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Yeni istemci bağlandı: " + clientSocket);
                pool.execute(new ClientHandler(clientSocket));
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        pool.shutdown();
    }

    static class ClientHandler implements Runnable {
        private Socket socket;

        public ClientHandler(Socket socket) {
            this.socket = socket;
        }

        @Override
        public void run() {
            try (
                DataInputStream dis = new DataInputStream(socket.getInputStream());
                DataOutputStream dos = new DataOutputStream(socket.getOutputStream());
            ) {
                while (true) {
                    String command = dis.readUTF();
                    if (command.equalsIgnoreCase("UPLOAD")) {
                        String fileName = dis.readUTF();
                        long fileSize = dis.readLong();

                        File file = new File(FILE_DIR, fileName);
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
                        dos.writeUTF("UPLOAD_OK");

                    } else if (command.equalsIgnoreCase("DOWNLOAD")) {
                        String fileName = dis.readUTF();
                        File file = new File(FILE_DIR, fileName);
                        if (file.exists()) {
                            dos.writeUTF("FOUND");
                            dos.writeLong(file.length());
                            try (FileInputStream fis = new FileInputStream(file)) {
                                byte[] buffer = new byte[4096];
                                int read;
                                while ((read = fis.read(buffer)) > 0) {
                                    dos.write(buffer, 0, read);
                                }
                            }
                        } else {
                            dos.writeUTF("NOT_FOUND");
                        }

                    } else if (command.equalsIgnoreCase("EXIT")) {
                        System.out.println("İstemci bağlantıyı kapattı: " + socket);
                        break;
                    }
                }
            } catch (IOException e) {
                System.out.println("Bağlantı hatası: " + socket);
            }
        }
    }
}

