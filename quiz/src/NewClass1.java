//2 interface 1 abstract class oluşturdum ve implementastonlarını yaptım
interface OdemeYontemi {
    void odemeYap(double tutar);
}

interface BildirimServisi {
    void gonder(String mesaj, String alici);
}

abstract class FiyatHesaplayici {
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
//farklı ödeme yöntemleri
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
//bildirim gönderme sms ve mail
class EmailBildirim implements BildirimServisi {
    @Override
    public void gonder(String mesaj, String alici) {
        System.out.println("E-mail gönderiliyor: " + alici + " Mesaj: " + mesaj);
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

