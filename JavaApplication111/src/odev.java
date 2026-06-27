
import java.awt.*;
import java.io.*;
import java.util.*;
import javax.swing.*;

public class odev {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("HTML dosyasının yolunu giriniz: ");

        String path = sc.nextLine();

        StringBuilder html = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                html.append(line.trim());
            }
        } catch (IOException e) {
            System.out.println("Dosya okunamadı: " + e.getMessage());
            return;
        }

        // Frame oluştur
        JFrame frame = new JFrame("HTML Görüntüleyici - Ödev 1");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        frame.add(new JScrollPane(panel));

        // Tokenize et
        String text = html.toString();
        StringTokenizer tokenizer = new StringTokenizer(text, "<>", true);

        Stack<String> tagStack = new Stack<>();
        boolean isTag = false;
        String lastTag = "";

        while (tokenizer.hasMoreTokens()) {
            String token = tokenizer.nextToken();

            if (token.equals("<")) {
                isTag = true;
            } else if (token.equals(">")) {
                isTag = false;
            } else {
                if (isTag) {
                    String tag = token.trim();
                    if (tag.startsWith("/")) {
                        lastTag = "";
                    } else {
                        lastTag = tag.split(" ")[0].toLowerCase();
                        tagStack.push(lastTag);
                    }
                } else {
                    String content = token.trim();
                    if (content.isEmpty()) {
                        continue;
                    }

                    switch (lastTag) {
                        case "h1":
                            addLabel(panel, content, 24, true);
                            break;
                        case "h2":
                            addLabel(panel, content, 20, true);
                            break;
                        case "h3":
                            addLabel(panel, content, 18, true);
                            break;
                        case "h4":
                            addLabel(panel, content, 16, true);
                            break;
                        case "h5":
                            addLabel(panel, content, 14, true);
                            break;
                        case "h6":
                            addLabel(panel, content, 12, true);
                            break;
                        case "p":
                            addLabel(panel, content, 13, false);
                            break;
                        case "span":
                            addLabel(panel, content, 12, false);
                            break;
                        case "label":
                            addLabel(panel, content, 13, false);
                            break;
                        case "a":
                            addLink(panel, content);
                            break;
                        case "button":
                            addButton(panel, content);
                            break;
                        case "input":
                            addInput(panel);
                            break;
                        default:
                            break;
                    }
                }
            }
        }

        frame.setSize(600, 500);
        frame.setVisible(true);
    }

    private static void addLabel(JPanel panel, String text, int size, boolean bold) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Arial", bold ? Font.BOLD : Font.PLAIN, size));
        panel.add(lbl);
    }

    private static void addLink(JPanel panel, String text) {
        JButton link = new JButton("<HTML><FONT color=\"#0000FF\"><U>" + text + "</U></FONT></HTML>");
        link.setHorizontalAlignment(SwingConstants.LEFT);
        link.setBorderPainted(false);
        link.setOpaque(false);
        link.setBackground(Color.WHITE);
        link.setToolTipText("Bağlantı: " + text);
        link.addActionListener(e -> JOptionPane.showMessageDialog(panel, "Bağlantıya tıkladınız: " + text));
        panel.add(link);
    }

    private static void addButton(JPanel panel, String text) {
        JButton btn = new JButton(text);
        btn.addActionListener(e -> JOptionPane.showMessageDialog(panel, "Butona tıkladınız: " + text));
        panel.add(btn);
    }

    private static void addInput(JPanel panel) {
        JTextField field = new JTextField(20);
        panel.add(field);
    }
}

