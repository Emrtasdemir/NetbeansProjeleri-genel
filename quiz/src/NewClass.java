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
        if (adet > 5) toplamFiyat = toplamFiyat * 0.9;

        if (odemeYontemi.equals("kredi")) {
            System.out.println("Kredi kartı ile ödeme: " + toplamFiyat);
        } else if (odemeYontemi.equals("nakit")) {
            System.out.println("Nakit ödeme: " + toplamFiyat);
        }

        stokMiktari -= adet;
        System.out.println("Kalan stok: " + stokMiktari);

        System.out.println("Email gönderiliyor: " + musteriEmail);
        System.out.println("Fatura tutarı: " + toplamFiyat + " TL");

        System.out.println("SMS gönderiliyor: Siparişiniz alındı!");
        System.out.println("LOG: " + kitapAdi + " satıldı. Adet: " + adet);
    }
}

// ========== YÜKSEK COHESION ÇÖZÜMÜ ==========
interface OdemeYontemi {
    void odemeYap(double tutar);
}

interface BildirimServisi {
    void gonder(String mesaj, String alici);
}

abstract class FiyatHesaplayici {
    abstract double hesapla(double birimFiyat, int adet);

    protected double indirimUygula(double toplamFiyat, int adet) {
        if (adet > 5) return toplamFiyat * 0.9;
        return toplamFiyat;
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

class StandartFiyatHesaplayici extends FiyatHesaplayici {
    @Override
    double hesapla(double birimFiyat, int adet) {
        return indirimUygula(birimFiyat * adet, adet);
    }
}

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

class StokYoneticisi {
    public boolean stokVarMi(Kitap kitap, int adet) {
        return kitap.getStok() >= adet;
    }

    public void stokGuncelle(Kitap kitap, int adet) {
        kitap.stokDusur(adet);
        System.out.println("Kalan stok: " + kitap.getStok());
    }
}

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
        if (!stokYoneticisi.stokVarMi(kitap, adet)) {
            System.out.println("Yeterli stok yok!");
            return;
        }

        double toplamFiyat = fiyatHesaplayici.hesapla(kitap.getFiyat(), adet);
        odemeYontemi.odemeYap(toplamFiyat);
        stokYoneticisi.stokGuncelle(kitap, adet);

        for (BildirimServisi b : bildirimler) {
            b.gonder("Siparişiniz alındı! Fatura: " + toplamFiyat + " TL", musteri);
        }

        System.out.println("LOG: " + kitap.getIsim() + " satıldı. Adet: " + adet);
    }
}

// ========== MAIN SINIFI ==========
public class CohesionSinavSorusu {
    public static void main(String[] args) {
        // Kötü cohesion örneğini çalıştır
        KitapYonetimi kotuKitap = new KitapYonetimi("Java Programlama", 100.0, 20, "musteri@example.com");
        kotuKitap.kitapSat(6, "kredi");

        System.out.println("\n========== YÜKSEK COHESION ÇÖZÜMÜ ==========");

        Kitap kitap = new Kitap("Java Programlama", 100.0, 20);
        FiyatHesaplayici fiyatHesaplayici = new StandartFiyatHesaplayici();
        StokYoneticisi stokYoneticisi = new StokYoneticisi();
        OdemeYontemi odemeYontemi = new KrediKartiOdeme();
        BildirimServisi email = new EmailBildirim();
        BildirimServisi sms = new SmsBildirim();

        KitapSatisYoneticisi satisYoneticisi = new KitapSatisYoneticisi(
                fiyatHesaplayici, stokYoneticisi, odemeYontemi, email, sms
        );

        satisYoneticisi.satisYap(kitap, 6, "musteri@example.com");
    }
}

