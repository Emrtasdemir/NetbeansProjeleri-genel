import java.util.ArrayList;
import java.util.List;

public class BankaKartı implements ATM {
    double bakiye = 0.0;
    private List<String> hesapHareketleri = new ArrayList<>();

    @Override
    public void paraYatir(double miktar) {
        bakiye += miktar;
        hesapHareketleri.add("Yatırılan: " + miktar + " TL");
    }

    @Override
    public void paraCek(double miktar) {
        if (bakiye >= miktar) {
            bakiye -= miktar;
            hesapHareketleri.add("Çekilen: " + miktar + " TL");
        } else {
            System.out.println("Yetersiz bakiye!");
        }
    }

    @Override
    public void bakiyeGoruntule() {
        System.out.println("Banka Kartı Bakiyesi: " + bakiye + " TL");
    }

    @Override
    public void hesapHareketleriniGoruntule() {
        System.out.println("Banka Kartı Hesap Hareketleri:");
        for (String hareket : hesapHareketleri) {
            System.out.println(hareket);
        }
    }

}
