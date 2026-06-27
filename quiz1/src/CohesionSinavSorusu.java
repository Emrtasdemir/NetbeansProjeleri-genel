/**
 * TASARIM MİMARİSİ SINAV SORUSU - COHESION (BAĞLAŞIKLIK)
 *
 * Aşağıdaki kod düşük cohesion (bağlaşıklık) problemi içermektedir.
 * Bir online kitap mağazası sistemi için yazılmış olan KitapYonetimi sınıfı
 *
 * GÖREV:
 * 1. Aşağıdaki kodu YÜKSEK COHESION prensiplerine göre yeniden tasarlayın
 * 2. Her sınıf tek bir sorumluluğa sahip olmalı (Single Responsibility Principle)
 * 3. En az 2 adet Interface kullanın
 * 4. En az 1 adet Abstract sınıf kullanın
 * 5. Her interface/abstract sınıf için uygun implementasyon sınıflar oluşturun
 * 6. Main metodunda yeni tasarımınızı test edin
 *
 * İPUCU: Şu sorumlulukları ayırın:
 * - Kitap bilgilerini yönetme (Model)
 * - Fiyat hesaplama (Hesaplama mantığı)
 * - Ödeme işlemleri (Farklı ödeme yöntemleri)
 * - Stok kontrolü (Depo yönetimi)
 * - Bildirim gönderme (Email, SMS gibi)
 *
 */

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




// ========== BU KISMI SİZ DOLDURACAKSINIZ ==========

/**
 * ÇÖZÜMÜNÜZ BURAYA:
 *
 * Aşağıya yüksek cohesion prensibine uygun tasarımınızı yazın:
 * - Interface'ler
 * - Abstract sınıf(lar)
 * - Concrete implementasyonlar
 * - Model sınıfları
 * - Main metodu
 */

// ÖRNEK ÇÖZÜM ŞABLONU (Sadece başlangıç, tamamlamanız gerekiyor):

/*
// 1. Interface örnekleri
interface OdemeYontemi {
    // TODO: Ödeme ile ilgili metodları tanımlayın
}

interface BildirimServisi {
    // TODO: Bildirim gönderme metodlarını tanımlayın
}

// 2. Abstract sınıf örneği
abstract class FiyatHesaplayici {
    // TODO: Fiyat hesaplama için abstract metodlar ve ortak metodlar
}

// 3. Model sınıfı
class Kitap {
    // TODO: Kitap bilgilerini tutan sınıf
}

// 4. Concrete implementasyonlar
class KrediKartiOdeme implements OdemeYontemi {
    // TODO: Kredi kartı ödeme implementasyonu
}

// 5. Ana yönetici sınıf (Dependency Injection ile)
class KitapSatisYoneticisi {
    // TODO: Diğer servisleri kullanarak satış işlemini yöneten sınıf
}
*/









//2 interface 1 abstract class oluşturdum ve implementastonlarını yaptım
interface OdemeYontemi {
    void odemeYap(double tutar);
}

interface BildirimServisi{
    void gonder(String mesaj, String alici);
}

abstract class FiyatHesaplayici{
    abstract double hesapla(double birimFiyat, int adet);
    
    //fiyat hesaplayıcıda extends kullanmak için indirim ekledim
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

    public String getIsim(){
    return isim; 
    }
    public double getFiyat(){
    return fiyat; 
    }
    public int getStok(){
    return stok; 
    }
    public void stokDusur(int adet){ 
    stok -= adet; }
}

class StandartFiyatHesaplayici extends FiyatHesaplayici {
    @Override
    double hesapla(double birimFiyat, int adet) {
        return indirimUygula(birimFiyat * adet, adet);
    }
}
//farklı ödeme yöntemleri nakit ve kk
class KrediKartiOdeme implements OdemeYontemi {
    @Override
    public void odemeYap(double tutar) {
        System.out.println("Kredi karti ile odeme: " + tutar + " TL");
    }
}

class NakitOdeme implements OdemeYontemi {
    @Override
    public void odemeYap(double tutar) {
        System.out.println("Nakit odeme: " + tutar + " TL");
    }
}
//bildirim gönderme sms ve mail
class EmailBildirim implements BildirimServisi {
    @Override
    public void gonder(String mesaj, String alici) {
        System.out.println("E-mail gonderiliyor: " + alici + " Mesaj: " + mesaj);
    }
}

class SmsBildirim implements BildirimServisi {
    @Override
    public void gonder(String mesaj, String alici) {
        System.out.println("SMS gönderiliyor: " + alici + " Mesaj: "+ mesaj);
    }
}

//stok kontrolü
class StokYoneticisi {
    public boolean stokVarMi(Kitap kitap, int adet) {
        return kitap.getStok() >= adet;
    }

    public void stokGuncelle(Kitap kitap, int adet) {
        kitap.stokDusur(adet);
        System.out.println("kalan stok: " + kitap.getStok());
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
            System.out.println("stok yok");
            return;
        }

        double toplamFiyat = fiyatHesaplayici.hesapla(kitap.getFiyat(), adet);
        odemeYontemi.odemeYap(toplamFiyat);
        stokYoneticisi.stokGuncelle(kitap, adet);

        for (BildirimServisi b : bildirimler) {
            b.gonder("Siparişiniz alindi \n Fatura: " + toplamFiyat + " TL", musteri);
        }

        System.out.println("LOG: " + kitap.getIsim() + " satildi. Adet: " + adet);
    }
}


public class CohesionSinavSorusu {
    public static void main(String[] args) {
        // Kötü cohesion örneğini çalıştır
        KitapYonetimi kotuKitap = new KitapYonetimi("Java Programlama", 100.0, 20, "musteri@example.com");
        kotuKitap.kitapSat(6, "kredi");

        System.out.println("\n YÜKSEK COHESION ");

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

