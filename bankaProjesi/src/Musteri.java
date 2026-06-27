public class Musteri {
    private String isim;
    private int musteriNumarasi;
    private String sifre;
    private ATM kart;

    public Musteri(String isim, int musteriNumarasi, String sifre, ATM kart) {
        this.isim = isim;
        this.musteriNumarasi = musteriNumarasi;
        this.sifre = sifre;
        this.kart = kart;
    }

    public String getIsim() {
        return isim;
    }

    public int getMusteriNumarasi() {
        return musteriNumarasi;
    }

    public String getSifre() {
        return sifre;
    }

    public ATM getKart() {
        return kart;
    }

    public void setKart(ATM kart) {
        this.kart = kart;
    }

    public void müşteriBilgileriniGoruntule() {
        System.out.println("Müşteri Adı: " + isim);
        System.out.println("Müşteri Numarası: " + musteriNumarasi);
        if (kart instanceof BankaKartı) {
            System.out.println("Banka Kartı Bakiyesi: " + ((BankaKartı) kart).bakiye + " TL");
        } else if (kart instanceof KrediKartı) {
            System.out.println("Kredi Kartı Borcu: " + ((KrediKartı) kart).borc + " TL");
        }
    }
}
