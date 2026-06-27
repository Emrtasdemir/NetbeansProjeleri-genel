import javax.swing.*;
import java.awt.*;
import java.nio.file.*;

public class HTMLReader {

    public void render(String fileName) {
        try {
            // HTML dosyasını oku
            String html = Files.readString(Path.of(fileName));

            // Pencere oluştur
            JFrame frame = new JFrame("HTML Görüntüleme");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new FlowLayout(FlowLayout.LEFT));
            frame.setSize(400, 300);

            // <title> etiketi -> pencere başlığı
            if (html.contains("<title>")) {
                String title = html.split("<title>")[1].split("</title>")[0];
                frame.setTitle(title);
            }

            // <h1> etiketi -> başlık
            if (html.contains("<h1>")) {
                String heading = html.split("<h1>")[1].split("</h1>")[0];
                JLabel lbl = new JLabel(heading);
                lbl.setFont(new Font("Arial", Font.BOLD, 20));
                frame.add(lbl);
            }

            // <label> etiketi -> JLabel
            String[] labels = html.split("<label>");
            for (int i = 1; i < labels.length; i++) {
                String text = labels[i].split("</label>")[0];
                frame.add(new JLabel(text));
            }

            // <input> etiketi -> JTextField
            String[] inputs = html.split("<input");
            for (int i = 1; i < inputs.length; i++) {
                String part = inputs[i];
                String value = "";
                if (part.contains("value=\"")) {
                    value = part.split("value=\"")[1].split("\"")[0];
                }
                JTextField field = new JTextField(value, 10);
                frame.add(field);
            }

            // <button> etiketi -> JButton
            if (html.contains("<button>")) {
                String buttonText = html.split("<button>")[1].split("</button>")[0];
                JButton button = new JButton(buttonText);
                frame.add(button);
            }

            // Göster
            frame.setVisible(true);

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Dosya okunamadı!");
        }
    }
}
