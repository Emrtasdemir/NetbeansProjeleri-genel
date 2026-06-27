//package sinav;

/**
 * ============================================================================
 *              UPCASTING UYGULAMA SINAVI
 * ============================================================================
 */

class Hayvan {
    protected String ad;
    protected int yas;
    protected String cinsiyet;

    public Hayvan(String ad, int yas, String cinsiyet) {
        this.ad = ad;
        this.yas = yas;
        this.cinsiyet = cinsiyet;
    }

    public void sesCikar() {
        System.out.println(ad + " ses çıkarıyor");
    }

    public void bilgiGoster() {
        System.out.println("Ad: " + ad + ", Yaş: " + yas + ", Cinsiyet: " + cinsiyet);
    }

    public String getAd() { return ad; }
    public int getYas() { return yas; }
}

class Aslan extends Hayvan {
    private double yeleSuzunlugu; // cm cinsinden

    public Aslan(String ad, int yas, String cinsiyet, double yeleSuzunlugu) {
        super(ad, yas, cinsiyet);
        this.yeleSuzunlugu = yeleSuzunlugu;
    }

    @Override
    public void sesCikar() {
        System.out.println(ad + " kükrüyor: ROARRR!");
    }

    public void avlan() {
        System.out.println(ad + " avlanıyor");
    }

    public double getYeleSuzunlugu() {
        return yeleSuzunlugu;
    }
}

class Zebra extends Hayvan {
    private int cizgiSayisi;

    public Zebra(String ad, int yas, String cinsiyet, int cizgiSayisi) {
        super(ad, yas, cinsiyet);
        this.cizgiSayisi = cizgiSayisi;
    }

    @Override
    public void sesCikar() {
        System.out.println(ad + " kişniyor: İhahahaha!");
    }

    public void kos() {
        System.out.println(ad + " hızla koşuyor");
    }

    public int getCizgiSayisi() {
        return cizgiSayisi;
    }
}

class Fil extends Hayvan {
    private double hortumUzunlugu; // metre cinsinden

    public Fil(String ad, int yas, String cinsiyet, double hortumUzunlugu) {
        super(ad, yas, cinsiyet);
        this.hortumUzunlugu = hortumUzunlugu;
    }

    @Override
    public void sesCikar() {
        System.out.println(ad + " böğürüyor: PRRRR!");
    }

    public void suSerpme() {
        System.out.println(ad + " hortumuyla su serpiyor");
    }

    public double getHortumUzunlugu() {
        return hortumUzunlugu;
    }
}

// ============================================================================
// SORU 1: UPCASTING İLE DİZİ OLUŞTURMA
// ============================================================================

class HayvanatBahcesi {
    private Hayvan[] hayvanlar;
    private int hayvanSayisi = 0;

    public HayvanatBahcesi(int kapasite) {
        // UPCASTING: Farklı hayvan türleri Hayvan[] dizisinde saklanabilir
        hayvanlar = new Hayvan[kapasite];
    }

    public void hayvanEkle(Hayvan hayvan) {
        // UPCASTING: Aslan, Zebra, Fil nesneleri otomatik olarak Hayvan tipine dönüşür
        if (hayvanSayisi < hayvanlar.length) {
            hayvanlar[hayvanSayisi] = hayvan;
            hayvanSayisi++;
        } else {
            System.out.println("Bahce dolu, daha fazla hayvan ekleme");
        }
    }

    public void tumHayvanlariListele() {
        // Döngü kullanarak tüm hayvanları dolaşın
        // Her hayvan için bilgiGoster() ve sesCikar() metodlarını çağırın
        // POLİMORFİZM: Her hayvan kendi override ettiği metotları çalıştırır
        System.out.println("Bahcedeki Hayvanlar:");
        System.out.println("-------------------");
        for (int i = 0; i < hayvanSayisi; i++) {
            hayvanlar[i].bilgiGoster();
            hayvanlar[i].sesCikar();
            System.out.println("-");
        }
    }

    public Hayvan[] getHayvanlar() {
        return hayvanlar;
    }

    public int getHayvanSayisi() {
        return hayvanSayisi;
    }
}

// ============================================================================
// SORU 2: UPCASTING İLE METOT PARAMETRESİ
// ============================================================================

class Veteriner {
    private String ad;

    public Veteriner(String ad) {
        this.ad = ad;
    }

    public void muayene(Hayvan hayvan) {
        // 1. "Dr. [ad] muayene ediyor:" mesajı
        System.out.println(ad + " muayene ediyor:");
        // 2. Hayvan bilgilerini göster
        hayvan.bilgiGoster();
        // 3. Yaşa göre değerlendirme
        int yas = hayvan.getYas();
        if (yas < 5) {
            System.out.println("Küçük hayvan");
        } else if (yas <= 25) {
            System.out.println("Orta yaşlı hayvan");
        } else {
            System.out.println("Yaşlı hayvan.");
        }
        System.out.println("-------------------------------");
    }
}

public class CastingSinavUygulamasi {
    public static void main(String[] args) {

        // Hayvanat bahçesi oluştur
        HayvanatBahcesi bahce = new HayvanatBahcesi(5);

        // SORU 1 TESTİ - UPCASTING İLE DİZİ OLUŞTURMA
        System.out.println("=== SORU 1: HAYVANLAR EKLENİYOR (UPCASTING) ===\n");

        // Her ekleme işleminde UPCASTING oluyor: Aslan/Zebra/Fil -> Hayvan
        bahce.hayvanEkle(new Aslan("Simba", 8, "Erkek", 45.5));
        bahce.hayvanEkle(new Aslan("Nala", 7, "Dişi", 30.0));
        bahce.hayvanEkle(new Zebra("Marty", 5, "Erkek", 120));
        bahce.hayvanEkle(new Zebra("Zara", 4, "Dişi", 135));
        bahce.hayvanEkle(new Fil("Dumbo", 15, "Erkek", 2.5));

        // Tüm hayvanları listele
        bahce.tumHayvanlariListele();

        // SORU 2 TESTİ - UPCASTING İLE METOT PARAMETRESİ
        System.out.println("\n=== SORU 2: VETERİNER MUAYENESİ (UPCASTING) ===\n");
        Veteriner vet = new Veteriner("Dr. Ayşe");

        // Farklı türdeki hayvanları muayene metoduna gönderin
        
        vet.muayene(new Aslan("Aslo", 3, "Erkek", 13.0));
        vet.muayene(new Zebra("Zebro", 6, "Dişi", 13));
        vet.muayene(new Fil("Filo", 12, "Erkek", 13.0));
    }
}

