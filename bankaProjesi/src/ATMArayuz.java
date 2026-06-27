import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class ATMArayuz {

    private static int currentUserIndex = -1;
    private static ArrayList<String> hesapHareketleri = new ArrayList<>();
    private static ArrayList<String> isimler = new ArrayList<>();
    private static ArrayList<String> sifreler = new ArrayList<>();
    private static ArrayList<Integer> musteriNumaralari = new ArrayList<>();
    private static ArrayList<Double> bankaBakiyeleri = new ArrayList<>();
    private static ArrayList<Double> krediBakiyeleri = new ArrayList<>();

    public static void main(String[] args) {
        JFrame frame = new JFrame("ATM Arayüzü");
        frame.setSize(500, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel panel = new JPanel();
        frame.add(panel);
        placeLoginUI(panel);
        frame.setVisible(true);
    }
    private static void placeLoginUI(JPanel panel) {
        panel.removeAll();
        panel.revalidate();
        panel.repaint();
        JLabel label = new JLabel("Müşteri Numarası:");
        JTextField musteriNumarasiField = new JTextField(20);
        JLabel labelSifre = new JLabel("Şifre:");
        JPasswordField sifreField = new JPasswordField(20);
        JButton girisButton = new JButton("Giriş Yap");
        JButton kayitOlButton = new JButton("Kayıt Ol");

        panel.add(label);
        panel.add(musteriNumarasiField);
        panel.add(labelSifre);
        panel.add(sifreField);
        panel.add(girisButton);
        panel.add(kayitOlButton);

        girisButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String musteriNumarasi = musteriNumarasiField.getText();
                String sifre = new String(sifreField.getPassword());

                if (isValidLogin(musteriNumarasi, sifre)) {
                    currentUserIndex = Integer.parseInt(musteriNumarasi) - 1;
                    showMainMenu(panel);
                } else {
                    JOptionPane.showMessageDialog(panel, "Geçersiz müşteri numarası veya şifre.");
                }
            }
        });

        kayitOlButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String isim = JOptionPane.showInputDialog(panel, "İsminizi girin:");
                String sifre = JOptionPane.showInputDialog(panel, "Şifrenizi girin:");

                int yeniMusteriNumarasi = musteriNumaralari.size() + 1;
                isimler.add(isim);
                sifreler.add(sifre);
                musteriNumaralari.add(yeniMusteriNumarasi);
                bankaBakiyeleri.add(0.0);
                krediBakiyeleri.add(0.0);
                JOptionPane.showMessageDialog(panel, "Yeni Müşteri Numarası: " + yeniMusteriNumarasi);
            }
        });
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
    }
    private static boolean isValidLogin(String musteriNumarasi, String sifre) {
        int musteriNumarasiInt = Integer.parseInt(musteriNumarasi);
        for (int i = 0; i < musteriNumaralari.size(); i++) {
            if (musteriNumaralari.get(i) == musteriNumarasiInt && sifreler.get(i).equals(sifre)) {
                return true;
            }
        }
        return false;
    }
    private static void showMainMenu(JPanel panel) {
        panel.removeAll();
        panel.revalidate();
        panel.repaint();
        JButton hesapHareketleriButton = new JButton("Hesap Hareketlerini Göster");
        JButton bankaKartButton = new JButton("Banka Kartı İşlemleri");
        JButton krediKartButton = new JButton("Kredi Kartı İşlemleri");
        JButton musteriBilgileriButton = new JButton("Müşteri Bilgileri");
        JButton sifreDegistirButton = new JButton("Şifre Değiştir");
        JButton geriDonButton = new JButton("Geri Dön");

        panel.add(hesapHareketleriButton);
        panel.add(bankaKartButton);
        panel.add(krediKartButton);
        panel.add(musteriBilgileriButton);
        panel.add(sifreDegistirButton);
        panel.add(geriDonButton);

        hesapHareketleriButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showHesapHareketleri(panel);
            }
        });
        bankaKartButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showBankaKartMenu(panel);
            }
        });
        krediKartButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showKrediKartMenu(panel);
            }
        });
        musteriBilgileriButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(panel, "Müşteri Bilgileri: "
                        + "\nİsim: " + isimler.get(currentUserIndex)
                        + "\nMüşteri Numarası: " + musteriNumaralari.get(currentUserIndex)
                        + "\nBanka Bakiyesi: " + bankaBakiyeleri.get(currentUserIndex)
                        + "\nKredi Limiti: " + krediBakiyeleri.get(currentUserIndex));
            }
        });
        sifreDegistirButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String eskiSifre = JOptionPane.showInputDialog(panel, "Eski şifrenizi girin:");
                String yeniSifre = JOptionPane.showInputDialog(panel, "Yeni şifrenizi girin:");
                if (sifreler.get(currentUserIndex).equals(eskiSifre)) {
                    sifreler.set(currentUserIndex, yeniSifre);
                    JOptionPane.showMessageDialog(panel, "Şifreniz başarıyla değiştirildi.");
                } else {
                    JOptionPane.showMessageDialog(panel, "Eski şifre yanlış.");
                }
            }
        });
        geriDonButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                placeLoginUI(panel);
            }
        });

        panel.setLayout(new GridLayout(6, 1));
    }
    private static void showHesapHareketleri(JPanel panel) {
        panel.removeAll();
        panel.revalidate();
        panel.repaint();
        if (hesapHareketleri.isEmpty()) {
            JOptionPane.showMessageDialog(panel, "Henüz hiçbir işlem yapılmadı.");
        } else {
            StringBuilder hareketler = new StringBuilder("Hesap Hareketleri:\n");
            for (String hareket : hesapHareketleri) {
                hareketler.append(hareket).append("\n");
            }
            JOptionPane.showMessageDialog(panel, hareketler.toString());
        }
        JButton geriDonButton = new JButton("Geri Dön");
        panel.add(geriDonButton);
        geriDonButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showMainMenu(panel);
            }
        });
        panel.setLayout(new FlowLayout());
    }
    private static void showBankaKartMenu(JPanel panel) {
        panel.removeAll();
        panel.revalidate();
        panel.repaint();

        JButton paraYatirButton = new JButton("Para Yatır");
        JButton paraCekButton = new JButton("Para Çek");
        JButton bakiyeGoruntuleButton = new JButton("Bakiye Görüntüle");
        JButton geriDonButton = new JButton("Geri Dön");

        panel.add(paraYatirButton);
        panel.add(paraCekButton);
        panel.add(bakiyeGoruntuleButton);
        panel.add(geriDonButton);

        paraYatirButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String miktarStr = JOptionPane.showInputDialog(panel, "Yatırılacak tutarı girin:");
                double miktar = Double.parseDouble(miktarStr);
                bankaBakiyeleri.set(currentUserIndex, bankaBakiyeleri.get(currentUserIndex) + miktar);
                hesapHareketleri.add("Para Yatırma: " + miktar + " TL");
                JOptionPane.showMessageDialog(panel, "Para başarıyla yatırıldı.");
            }
        });
        paraCekButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String miktarStr = JOptionPane.showInputDialog(panel, "Çekilecek tutarı girin:");
                double miktar = Double.parseDouble(miktarStr);
                if (bankaBakiyeleri.get(currentUserIndex) >= miktar) {
                    bankaBakiyeleri.set(currentUserIndex, bankaBakiyeleri.get(currentUserIndex) - miktar);
                    hesapHareketleri.add("Para Çekme: " + miktar + " TL");
                    JOptionPane.showMessageDialog(panel, "Para başarıyla çekildi.");
                } else {
                    JOptionPane.showMessageDialog(panel, "Yetersiz bakiye.");
                }
            }
        });
        bakiyeGoruntuleButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(panel, "Banka Bakiyesi: " + bankaBakiyeleri.get(currentUserIndex) + " TL");
            }
        });
        geriDonButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showMainMenu(panel);
            }
        });
        panel.setLayout(new GridLayout(4, 1));
    }
    private static void showKrediKartMenu(JPanel panel) {
        panel.removeAll();
        panel.revalidate();
        panel.repaint();

        JButton borcOdemeButton = new JButton("Nakit Avans Çek");
        JButton krediLimitiArtirButton = new JButton("Kredi Limiti Artır");
        JButton krediLimitiAzaltButton = new JButton("Kredi Limiti Azalt");
        JButton geriDonButton = new JButton("Geri Dön");

        panel.add(borcOdemeButton);
        panel.add(krediLimitiArtirButton);
        panel.add(krediLimitiAzaltButton);
        panel.add(geriDonButton);

        borcOdemeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String miktarStr = JOptionPane.showInputDialog(panel, "Çekilecek tutarı girin:");
                double miktar = Double.parseDouble(miktarStr);
                if (krediBakiyeleri.get(currentUserIndex) >= miktar) {
                    krediBakiyeleri.set(currentUserIndex, krediBakiyeleri.get(currentUserIndex) - miktar);
                    hesapHareketleri.add("Çekilen nakit avans: " + miktar + " TL");
                    JOptionPane.showMessageDialog(panel, "Nakit avans çekildi.");
                } else {
                    JOptionPane.showMessageDialog(panel, "Yetersiz bakiye.");
                }
            }
        });
        krediLimitiArtirButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String miktarStr = JOptionPane.showInputDialog(panel, "Artırılacak kredi limiti miktarını girin:");
                double miktar = Double.parseDouble(miktarStr);
                krediBakiyeleri.set(currentUserIndex, krediBakiyeleri.get(currentUserIndex) + miktar);
                hesapHareketleri.add("Kredi Limiti Artırma: " + miktar + " TL");
                JOptionPane.showMessageDialog(panel, "Kredi limiti başarıyla artırıldı.");
            }
        });
        krediLimitiAzaltButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String miktarStr = JOptionPane.showInputDialog(panel, "Azaltılacak kredi limiti miktarını girin:");
                double miktar = Double.parseDouble(miktarStr);
                if (krediBakiyeleri.get(currentUserIndex) >= miktar) {
                    krediBakiyeleri.set(currentUserIndex, krediBakiyeleri.get(currentUserIndex) - miktar);
                    hesapHareketleri.add("Kredi Limiti Azaltma: " + miktar + " TL");
                    JOptionPane.showMessageDialog(panel, "Kredi limiti başarıyla azaltıldı.");
                } else {
                    JOptionPane.showMessageDialog(panel, "Yetersiz kredi limiti.");
                }
            }
        });
        geriDonButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                showMainMenu(panel);
            }
        });
        panel.setLayout(new GridLayout(4, 1));
    }
}
