
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;
import java.net.ConnectException;

//4444 protu kullanılıyo olabilir 
//taskkill /PID 7788 /F ile kapatıp denemen lazım
public class Server {
    public static void main(String[] args) throws IOException {
        
        //nesne olusturduk 4444 porttan dınlıyo 
        ServerSocket server = new ServerSocket(4444);
        
        //server dınlemeye baslıyo ve baglantı olusturuyo giriş cıkıs verileri
        Socket client = server.accept();
        
        while(true){
            //byte byte okuyor 
        InputStreamReader in = new InputStreamReader(client.getInputStream());
        //byte byte okumak yerıne satır satır okuduk
        BufferedReader br = new BufferedReader(in);
        
        //cliente veri göndermek için 
        PrintWriter print = new PrintWriter(client.getOutputStream());
        
        //veriyi okuduk isteği aldıktan sonra
        String gelenVeri = br.readLine();
        
        System.out.println("Gelen veri: " + gelenVeri);
        
        
        Scanner scanner = new Scanner(System.in);
        System.out.println("Send ------>");
        String send = scanner.nextLine();
        
        print.println(send);
        print.flush();//bekltemden dırek gonderir
        
        }
        
    }
}
