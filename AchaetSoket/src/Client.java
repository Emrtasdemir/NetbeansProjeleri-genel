
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;
import java.net.ConnectException;

public class Client {
    public static void main(String[] args) throws IOException {
        //socket nesnesı olusturup sunucu verılerı gırıldı 
        Socket client = new Socket("localhost", 4444);
        
        while (true) {            
            
        //okuma işlemleri yapıldı
        InputStreamReader isr = new InputStreamReader(client.getInputStream());
        BufferedReader br = new BufferedReader(isr);
        //yazma işlemleri yapıldı
        PrintWriter print = new PrintWriter(client.getOutputStream());
        
        System.out.println("Send ----> ");
        Scanner scanner = new Scanner(System.in);
        
        print.println(scanner.nextLine());
        print.flush();
        
        System.out.println("Gelen veri: " +br.readLine());
    }
}
}