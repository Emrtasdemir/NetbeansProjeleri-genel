// ========== 1. INTERFACE'LER ==========

interface OdemeYontemi {
    void odemeYap(double tutar);
}

interface BildirimServisi {
    void gonder(String mesaj, String alici);
}

// ========== 2. ABSTRACT SINIF ==========

abstract class FiyatHesaplayici {
    abstract double hesapla(double birimFiyat, int adet);

    // Ortak yardımcı metodlar eklenebilir
    protected double indirimUygula(double toplamFiyat, int adet) {
        if (adet > 5) {
            return toplamFiyat * 0.9; // %10 indirim
        }
        return toplamFiyat;
    }
}

// ========== 3. MODEL SINIFI ==========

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

    // Çok fazla sorumluluk bir arada!
    public void kitapSat(int adet, String odemeYontemi) {
        // Stok kontrolü
        if (stokMiktari < adet) {
            System.out.println("Yeterli stok yok!");
            return;
        }

        // Fiyat hesaplama
        double toplamFiyat = fiyat * adet;
        if (adet > 5) {
            toplamFiyat = toplamFiyat * 0.9; // %10 indirim
        }

        // Ödeme işlemi
        if (odemeYontemi.equals("kredi")) {
            System.out.println("Kredi kartı ile ödeme: " + toplamFiyat);
        } else if (odemeYontemi.equals("nakit")) {
            System.out.println("Nakit ödeme: " + toplamFiyat);
        }

        // Stok güncelleme
        stokMiktari -= adet;
        System.out.println("Kalan stok: " + stokMiktari);

        // Email gönderme
        System.out.println("Email gönderiliyor: " + musteriEmail);
        System.out.println("Fatura tutarı: " + toplamFiyat + " TL");

        // SMS gönderme
        System.out.println("SMS gönderiliyor: Siparişiniz alındı!");

        // Log kaydetme
        System.out.println("LOG: " + kitapAdi + " satıldı. Adet: " + adet);
    }
}

// Test için kötü örnek
class KotuOrnekTest {
    public static void calistir() {
        System.out.println("========== DÜŞÜK COHESION ÖRNEĞİ ==========");
        KitapYonetimi kitap = new KitapYonetimi("Java Programlama", 100.0, 20, "musteri@example.com");
        kitap.kitapSat(6, "kredi");
    }
}
class Kitap {
    private String isim;
    private double fiyat;
    private int stok;

    public Kitap(String isim, double fiyat, int stok) {
        this.isim = isim;
        this.fiyat = fiyat;
        this.stok = stok;
    }

    public String getIsim() { return isim; }
    public double getFiyat() { return fiyat; }
    public int getStok() { return stok; }
    public void stokDusur(int adet) { stok -= adet; }
}

// ========== 4. CONCRETE IMPLEMENTASYONLAR ==========

// Fiyat hesaplama
class StandartFiyatHesaplayici extends FiyatHesaplayici {
    @Override
    double hesapla(double birimFiyat, int adet) {
        double toplam = birimFiyat * adet;
        return indirimUygula(toplam, adet);
    }
}

// Ödeme yöntemleri
class KrediKartiOdeme implements OdemeYontemi {
    @Override
    public void odemeYap(double tutar) {
        System.out.println("Kredi kartı ile ödeme: " + tutar + " TL");
    }
}

class NakitOdeme implements OdemeYontemi {
    @Override
    public void odemeYap(double tutar) {
        System.out.println("Nakit ödeme: " + tutar + " TL");
    }
}

// Bildirim servisleri
class EmailBildirim implements BildirimServisi {
    @Override
    public void gonder(String mesaj, String alici) {
        System.out.println("Email gönderiliyor: " + alici + " Mesaj: " + mesaj);
    }
}

class SmsBildirim implements BildirimServisi {
    @Override
    public void gonder(String mesaj, String alici) {
        System.out.println("SMS gönderiliyor: " + alici + " Mesaj: " + mesaj);
    }
}

// ========== 5. STOK YÖNETİMİ ==========

class StokYoneticisi {
    public boolean stokVarMi(Kitap kitap, int adet) {
        return kitap.getStok() >= adet;
    }

    public void stokGuncelle(Kitap kitap, int adet) {
        kitap.stokDusur(adet);
        System.out.println("Kalan stok: " + kitap.getStok());
    }
}

// ========== 6. ANA YÖNETİCİ SINIF ==========

class KitapSatisYoneticisi {
    private FiyatHesaplayici fiyatHesaplayici;
    private StokYoneticisi stokYoneticisi;
    private OdemeYontemi odemeYontemi;
    private BildirimServisi[] bildirimler;

    public KitapSatisYoneticisi(FiyatHesaplayici fiyatHesaplayici,
                                StokYoneticisi stokYoneticisi,
                                OdemeYontemi odemeYontemi,
                                BildirimServisi... bildirimler) {
        this.fiyatHesaplayici = fiyatHesaplayici;
        this.stokYoneticisi = stokYoneticisi;
        this.odemeYontemi = odemeYontemi;
        this.bildirimler = bildirimler;
    }

    public void satisYap(Kitap kitap, int adet, String musteri) {
        // Stok kontrolü
        if (!stokYoneticisi.stokVarMi(kitap, adet)) {
            System.out.println("Yeterli stok yok!");
            return;
        }

        // Fiyat hesaplama
        double toplamFiyat = fiyatHesaplayici.hesapla(kitap.getFiyat(), adet);

        // Ödeme işlemi
        odemeYontemi.odemeYap(toplamFiyat);

        // Stok güncelleme
        stokYoneticisi.stokGuncelle(kitap, adet);

        // Bildirim gönderme
        for (BildirimServisi b : bildirimler) {
            b.gonder("Siparişiniz alındı! Fatura: " + toplamFiyat + " TL", musteri);
        }

        // Log kaydı
        System.out.println("LOG: " + kitap.getIsim() + " satıldı. Adet: " + adet);
    }
}

// ========== 7. MAIN METODU ==========

public class CohesionSinavSorusu {
    public static void main(String[] args) {
        // Kötü örneği çalıştır
        KotuOrnekTest.calistir();

        System.out.println("\n========== YÜKSEK COHESION ÇÖZÜMÜ ==========");

        // Kitap modeli
        Kitap kitap = new Kitap("Java Programlama", 100.0, 20);

        // Servisler
        FiyatHesaplayici fiyatHesaplayici = new StandartFiyatHesaplayici();
        StokYoneticisi stokYoneticisi = new StokYoneticisi();
        OdemeYontemi odemeYontemi = new KrediKartiOdeme();
        BildirimServisi email = new EmailBildirim();
        BildirimServisi sms = new SmsBildirim();

        // Kitap satış yöneticisi
        KitapSatisYoneticisi satisYoneticisi = new KitapSatisYoneticisi(
                fiyatHesaplayici, stokYoneticisi, odemeYontemi, email, sms
        );

        // Satış işlemi
        satisYoneticisi.satisYap(kitap, 6, "musteri@example.com");
    }
}