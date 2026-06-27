import java.util.ArrayList;
import java.util.List;

public class KrediKartı implements ATM {
    double borc = 0.0;
    private double krediLimiti = 3000.0;
    private List<String> hesapHareketleri = new ArrayList<>();

    @Override
    public void paraYatir(double miktar) {
        borc -= miktar;
        if (borc < 0) borc = 0;
        hesapHareketleri.add("Ödenen: " + miktar + " TL");
    }

    @Override
    public void paraCek(double miktar) {
        if (borc + miktar <= krediLimiti) {
            borc += miktar;
            hesapHareketleri.add("Nakit Avans Çekilen: " + miktar + " TL");
        } else {
            System.out.println("Yetersiz kredi limiti!");
        }
    }

    @Override
    public void bakiyeGoruntule() {
        System.out.println("Kredi Kartı Borcu: " + borc + " TL");
    }

    @Override
    public void hesapHareketleriniGoruntule() {
        System.out.println("Kredi Kartı Hesap Hareketleri:");
        for (String hareket : hesapHareketleri) {
            System.out.println(hareket);
        }
    }

    
    public void borcGoruntule() {
        System.out.println("Kredi Kartı Borcu: " + borc + " TL");
    }

    public void limitArtir(double miktar) {
        krediLimiti += miktar;
        System.out.println("Kredi limiti " + miktar + " TL arttırıldı. Yeni limit: " + krediLimiti + " TL");
    }
}
