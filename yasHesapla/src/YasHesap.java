public class YasHesap {
    private String isim;
    private int yas;

    // Yapıcı metod (constructor), yas ve isim parametrelerini alıyor
    public YasHesap(int yas, String isim) {
        this.isim = isim;
        this.yas = yas;
        
    }

    // İsmi döndüren getter metodu
    public String getIsim() {
        return isim;
    }

    // Yaşı döndüren getter metodu
    public int getYas() {
        return yas;
    }

    // Yaşı ayarlayan setter metodu
    public void setYas(int yas) {
        if (yas < 0) {
            System.out.println("Yas hatali..");
        } else {
            this.yas = yas;
        }
    }

    // Yaş ortalamasını hesaplayan metod
    public static double yasOrtalamasiHesapla(YasHesap ogrenci1, YasHesap ogrenci2, YasHesap ogrenci3) {
        int toplamYas = ogrenci1.getYas() + ogrenci2.getYas() + ogrenci3.getYas();
        return (double) toplamYas / 3;
    }

    public static void main(String[] args) {
        // Üç öğrenci nesnesi oluşturuyoruz
        YasHesap ogrenci1 = new YasHesap(18, "Ali");
        YasHesap ogrenci2 = new YasHesap(20, "Ayşe");
        YasHesap ogrenci3 = new YasHesap(19, "Mehmet");

        // Yaş ortalamasını hesaplayıp ekrana yazdırıyoruz
        double ortalamaYas = yasOrtalamasiHesapla(ogrenci1, ogrenci2, ogrenci3);
        System.out.println("Öğrencilerin yaş ortalaması: " + ortalamaYas);
    }
}
