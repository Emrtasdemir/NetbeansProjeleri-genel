import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.Scanner;

public class Tokenizer{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("HTML dosyasının yolunu girin: ");
        String path = sc.nextLine();

        
        String html = oku(path);
        if (html == null) {
            System.out.println("Dosya okunamadi");
            return;
        }

      
        JFrame frame = new JFrame("Tokenizer Ödevi");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        frame.add(new JScrollPane(panel));

        
        while (html.contains("<")) {
            int bas = html.indexOf("<");
            int son = html.indexOf(">", bas);
            if (son == -1) {
            break;
            }
            String etiket = html.substring(bas + 1, son).trim();
            int sonrakiBas = html.indexOf("<", son + 1);
            String icerik = "";
            if (sonrakiBas != -1) {
                icerik = html.substring(son + 1, sonrakiBas).trim();
            }

            
            if (!etiket.startsWith("/")) {
                if (etiket.startsWith("h")) {
                    
                    panel.add(new JLabel(icerik));
                } else if (etiket.startsWith("p")) {
                    panel.add(new JLabel(icerik));
                } else if (etiket.startsWith("label")) {
                    panel.add(new JLabel(icerik));
                } else if (etiket.startsWith("span")) {
                    panel.add(new JLabel(icerik));
                } else if (etiket.startsWith("button")) {
                    JButton btn = new JButton(icerik);
                    panel.add(btn);
                } else if (etiket.startsWith("a")) {
                    JButton link = new JButton(icerik);
                    panel.add(link);
                } else if (etiket.startsWith("input")) {
                    JTextField tf = new JTextField(10);
                    panel.add(tf);
                }
            }

            if (sonrakiBas == -1) {
                break;
            }
            html = html.substring(sonrakiBas);
        }

        frame.setSize(600, 400);
        frame.setVisible(true);
    }

    
    public static String oku(String path) { 
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            StringBuilder sb = new StringBuilder();
            String satir;
            while ((satir = br.readLine()) != null) {//satır sonunu görünce alt satıra geç
                sb.append(satir.trim());
            }
            return sb.toString();
        } catch (IOException e) {
            return null;
        }
    }
}
