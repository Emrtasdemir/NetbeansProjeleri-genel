public class Musteri {
    private String musteriNumarasi;
    private String isim;
    private String sifre;
    private Hesap hesap;

    public Musteri(String musteriNumarasi, String isim, String sifre, Hesap hesap) {
        this.musteriNumarasi = musteriNumarasi;
        this.isim = isim;
        this.sifre = sifre;
        this.hesap = hesap;
    }

    public String getMusteriNumarasi() {
        return musteriNumarasi;
    }

    public String getIsim() {
        return isim;
    }

    public String getSifre() {
        return sifre;
    }

    public Hesap getHesap() {
        return hesap;
    }

    // 3 tane örnek müşteri ekliyoruz
    public static Musteri musteriBul(String numara) {
        switch (numara) {
            case "12345":
                return new Musteri("12345", "Emir", "11", new BankaHesabi(5000)); // Banka Hesabı
            case "67890":
                return new Musteri("67890", "Nujinda", "22", new KrediHesabi(3000));  // Kredi Hesabı
            case "11223":
                return new Musteri("11223", "Net", "33", new FaizliHesap(2000, 5)); // Faizli Hesap
            default:
                return null; // Müşteri bulunamazsa null döndür
        }
    }
}


