import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class KutuphaneYonetimSistemi {

    public static void main(String[] args) {
        // Ana pencere oluşturma
        JFrame frame = new JFrame("Kütüphane Yönetim Sistemi - Kitap Ekle");
        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Panel oluşturma
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 2, 10, 10));

        // Bileşenler
        JLabel labelBookName = new JLabel("Kitap Adı:");
        JTextField textBookName = new JTextField();

        JLabel labelAuthor = new JLabel("Yazar:");
        JTextField textAuthor = new JTextField();

        JLabel labelPublisher = new JLabel("Yayınevi:");
        JTextField textPublisher = new JTextField();

        JLabel labelYear = new JLabel("Yayın Yılı:");
        JTextField textYear = new JTextField();

        JLabel labelStatus = new JLabel("Durum:");
        JComboBox<String> comboStatus = new JComboBox<>(new String[]{"Mevcut", "Ödünçte"});

        JButton buttonAdd = new JButton("Kitap Ekle");

        // Panel bileşenlerini ekleme
        panel.add(labelBookName);
        panel.add(textBookName);

        panel.add(labelAuthor);
        panel.add(textAuthor);

        panel.add(labelPublisher);
        panel.add(textPublisher);

        panel.add(labelYear);
        panel.add(textYear);

        panel.add(labelStatus);
        panel.add(comboStatus);

        panel.add(new JLabel()); // Boşluk
        panel.add(buttonAdd);

        // Eylem dinleyicisi
        buttonAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String bookName = textBookName.getText();
                String author = textAuthor.getText();
                String publisher = textPublisher.getText();
                String year = textYear.getText();
                String status = (String) comboStatus.getSelectedItem();

                if (bookName.isEmpty() || author.isEmpty() || publisher.isEmpty() || year.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Lütfen tüm alanları doldurun!", "Hata", JOptionPane.ERROR_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(frame, "Kitap başarıyla eklendi:\n"
                            + "Adı: " + bookName + "\n"
                            + "Yazar: " + author + "\n"
                            + "Yayınevi: " + publisher + "\n"
                            + "Yayın Yılı: " + year + "\n"
                            + "Durum: " + status);
                }
            }
        });

        // Frame'e panel ekleme
        frame.add(panel);
        frame.setVisible(true);
    }
}