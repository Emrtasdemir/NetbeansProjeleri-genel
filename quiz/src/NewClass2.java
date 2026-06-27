// ========== DÜŞÜK COHESION - KÖTÜ TASARIM ==========
class KitapYonetimi {
    private String kitapAdi;
    private double fiyat;
    private int stokMiktari;
    private String musteriEmail;

    public KitapYonetimi(String kitapAdi, double fiyat, int stokMiktari, String musteriEmail) {
        this.kitapAdi = kitapAdi;
        this.fiyat = fiyat;
        this.stokMiktari = stokMiktari;
        this.musteriEmail = musteriEmail;
    }

    public void kitapSat(int adet, String odemeYontemi) {
        if (stokMiktari < adet) {
            System.out.println("Yeterli stok yok!");
            return;
        }

        double toplamFiyat = fiyat * adet;
        if (adet > 5) toplamFiyat *= 0.9;

        if (odemeYontemi.equals("kredi"))
            System.out.println("Kredi kartı ile ödeme: " + toplamFiyat);
        else
            System.out.println("Nakit ödeme: " + toplamFiyat);

        stokMiktari -= adet;
        System.out.println("Kalan stok: " + stokMiktari);

        System.out.println("Email gönderiliyor: " + musteriEmail);
        System.out.println("SMS gönderiliyor: Siparişiniz alındı!");
        System.out.println("LOG: " + kitapAdi + " satıldı. Adet: " + adet);
    }
}

// ========== YÜKSEK COHESION - İYİ TASARIM ==========

// 1. Interface'ler
interface OdemeYontemi {
    void odemeYap(double tutar);
}

interface BildirimServisi {
    void bildirimGonder(String mesaj, String alici);
}

// 2. Abstract sınıf (fiyat hesaplama mantığı)
abstract class FiyatHesaplayici {
    abstract double hesapla(double birimFiyat, int adet);

    protected double indirimUygula(double toplam, int adet) {
        return (adet > 5) ? toplam * 0.9 : toplam;
    }
}

// 3. Model sınıfı
class Kitap {
    private String ad;
    private double fiyat;
    private int stok;

    public Kitap(String ad, double fiyat, int stok) {
        this.ad = ad;
        this.fiyat = fiyat;
        this.stok = stok;
    }

    public String getAd() { return ad; }
    public double getFiyat() { return fiyat; }
    public int getStok() { return stok; }
    public void stokDusur(int adet) { stok -= adet; }
}

// 4. Concrete sınıflar
class BasitFiyatHesaplayici extends FiyatHesaplayici {
    double hesapla(double birimFiyat, int adet) {
        return indirimUygula(birimFiyat * adet, adet);
    }
}

class KrediKartiOdeme implements OdemeYontemi {
    public void odemeYap(double tutar) {
        System.out.println("Kredi kartı ile ödeme yapıldı: " + tutar + " TL");
    }
}

class EmailBildirim implements BildirimServisi {
    public void bildirimGonder(String mesaj, String alici) {
        System.out.println("Email gönderildi → " + alici + ": " + mesaj);
    }
}

class StokYoneticisi {
    public boolean stokYeterliMi(Kitap kitap, int adet) {
        return kitap.getStok() >= adet;
    }

    public void stokAzalt(Kitap kitap, int adet) {
        kitap.stokDusur(adet);
        System.out.println("Yeni stok: " + kitap.getStok());
    }
}

// 5. Ana yönetici sınıf
class KitapSatisYoneticisi {
    private FiyatHesaplayici fiyatHesaplayici;
    private OdemeYontemi odemeYontemi;
    private BildirimServisi bildirimServisi;
    private StokYoneticisi stokYoneticisi;

    public KitapSatisYoneticisi(FiyatHesaplayici fiyatHesaplayici,
                                OdemeYontemi odemeYontemi,
                                BildirimServisi bildirimServisi,
                                StokYoneticisi stokYoneticisi) {
        this.fiyatHesaplayici = fiyatHesaplayici;
        this.odemeYontemi = odemeYontemi;
        this.bildirimServisi = bildirimServisi;
        this.stokYoneticisi = stokYoneticisi;
    }

    public void satisYap(Kitap kitap, int adet, String musteriEmail) {
        if (!stokYoneticisi.stokYeterliMi(kitap, adet)) {
            System.out.println("Stok yetersiz!");
            return;
        }

        double toplamFiyat = fiyatHesaplayici.hesapla(kitap.getFiyat(), adet);
        odemeYontemi.odemeYap(toplamFiyat);
        stokYoneticisi.stokAzalt(kitap, adet);
        bildirimServisi.bildirimGonder("Siparişiniz başarıyla alındı. Tutar: " + toplamFiyat + " TL", musteriEmail);

        System.out.println("LOG: " + kitap.getAd() + " satıldı. Adet: " + adet);
    }
}

// ========== MAIN SINIFI ==========
public class CohesionSinavSorusu {
    public static void main(String[] args) {
        // Kötü cohesion örneği
        KitapYonetimi kotu = new KitapYonetimi("Java Programlama", 100.0, 10, "musteri@example.com");
        kotu.kitapSat(6, "kredi");

        System.out.println("\n========== YÜKSEK COHESION ÇÖZÜMÜ ==========");

        // İyi cohesion örneği
        Kitap kitap = new Kitap("Java Programlama", 100.0, 10);
        KitapSatisYoneticisi yonetici = new KitapSatisYoneticisi(
                new BasitFiyatHesaplayici(),
                new KrediKartiOdeme(),
                new EmailBildirim(),
                new StokYoneticisi()
        );

        yonetici.satisYap(kitap, 6, "musteri@example.com");
    }
}

