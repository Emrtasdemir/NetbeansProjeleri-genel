import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BankaGUI {
    private JFrame frame;
    private JTextField musteriNumarasiField;
    private JPasswordField sifreField;
    private Musteri musteri;
    private Hesap hesap;

    public BankaGUI() {
        frame = new JFrame("Banka Otomasyonu");
        frame.setSize(600, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        // Kullanıcı girişi
        JLabel musteriNumarasiLabel = new JLabel("Müşteri Numarası:");
        musteriNumarasiLabel.setBounds(30, 30, 150, 25);
        frame.add(musteriNumarasiLabel);
        
        musteriNumarasiField = new JTextField();
        musteriNumarasiField.setBounds(200, 30, 150, 25);
        frame.add(musteriNumarasiField);
        
        JLabel sifreLabel = new JLabel("Şifre:");
        sifreLabel.setBounds(30, 70, 150, 25);
        frame.add(sifreLabel);
        
        sifreField = new JPasswordField();
        sifreField.setBounds(200, 70, 150, 25);
        frame.add(sifreField);

        JButton loginButton = new JButton("Giriş Yap");
        loginButton.setBounds(200, 120, 150, 30);
        frame.add(loginButton);

        loginButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String musteriNumarasi = musteriNumarasiField.getText();
                String sifre = new String(sifreField.getPassword());

                musteri = Musteri.musteriBul(musteriNumarasi);
                if (musteri != null && sifre.equals(musteri.getSifre())) {
                    hesap = musteri.getHesap();
                    JOptionPane.showMessageDialog(frame, musteri.getIsim() + " olarak giriş yaptınız.");
                } else {
                    JOptionPane.showMessageDialog(frame, "Geçersiz giriş.");
                }
            }
        });

        // Para transferi
        JButton paraTransferiButton = new JButton("Para Transferi");
        paraTransferiButton.setBounds(30, 180, 150, 30);
        frame.add(paraTransferiButton);

        paraTransferiButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String hedefHesapNumarasi = JOptionPane.showInputDialog("Hedef Hesap Numarasını Girin:");
                double miktar = Double.parseDouble(JOptionPane.showInputDialog("Transfer Edilecek Miktarı Girin:"));

                Musteri hedefMusteri = Musteri.musteriBul(hedefHesapNumarasi);
                if (hedefMusteri != null) {
                    hesap.paraTransferi(hedefMusteri.getHesap(), miktar);
                } else {
                    JOptionPane.showMessageDialog(frame, "Hedef hesap bulunamadı.");
                }
            }
        });

        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new BankaGUI();
    }
}
