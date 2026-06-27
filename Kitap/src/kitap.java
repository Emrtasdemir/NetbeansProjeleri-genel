/*  Kitap Sınıfı
Kitap adlı bir sınıf oluşturun. Kitap sınıfında kitapAdi, yazar ve sayfaSayisi adında değişkenler olsun.
Değişkenlerin doğrudan erişimini kapatın ve gerekli getter/setter metodlarını ekleyin.
Kitap sınıfına, kitap bilgilerini ekrana yazdıran bir bilgiYazdir() metodu ekleyin.
Ana sınıfta en az 3 kitap nesnesi oluşturun ve kitaplardan sayfa sayısı 200’den fazla olanları listeleyen bir metod yazın.  */

public class kitap {

    private String kitapAdi;
    private String yazar;
    private int sayfaSayisi;

    public kitap(String kitapAdi, String yazar, int sayfaSayisi) {
        this.kitapAdi = kitapAdi;
        this.yazar = yazar;
        this.sayfaSayisi = sayfaSayisi;

    }

    public String getKitapAdi() {
        return kitapAdi;
    }

    public String getYazar() {
        return yazar;
    }

    public int getsayfaSayisi() {
        return sayfaSayisi;
    }

    public void setSayfaSayisi(int sayfaSayisi) {
        if (sayfaSayisi < 0) {
            System.out.println("Sayfa Sayisi Hatali.");
        } else {
            this.sayfaSayisi = sayfaSayisi;
        }
    }

    public void kitapYazdir() {
        if (sayfaSayisi >= 200) {
            String kitapBilgileri = "Kitap Adı: " + this.kitapAdi + ", Yazar: " + this.yazar + ", Sayfa Sayısı: " + this.sayfaSayisi;
            System.out.println("Kitap Bilgileri: " + kitapBilgileri);
        }
    }

    public static void main(String[] args) {

        kitap kitap1 = new kitap("Ali Baba", "Müslüm Gürses", 800);
        kitap kitap2 = new kitap("Bremen Mizikacilari", "Tosltoy", 650);
        kitap kitap3 = new kitap("Alice Harika", "Emir Taşdemir", 150);

        kitap1.kitapYazdir();
        kitap2.kitapYazdir();
        kitap3.kitapYazdir();

    }

}
