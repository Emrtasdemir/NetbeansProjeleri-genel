/* Örnek 2: Çalışan Maaş Hesaplama

Bir Calisan arayüzü oluşturun ve içinde maasHesapla(), mesaiEkle(int saat) ve bilgiYazdir()
metotlarını tanımlayın. MaviYaka ve BeyazYaka sınıflarını bu arayüzü kullanarak oluşturun.
MaviYaka çalışanı için saatlik ücret 20 TL, BeyazYaka çalışanı için saatlik ücret 50 TL olsun. Her iki
sınıfta mesaiEkle() metodu ile eklenen saat kadar maaş artsın. TestCalisan sınıfında, farklı mesai
saatleri için iki nesne oluşturup maaş hesaplamalarını test edin.  */



interface Calisan {
    double maasHesapla();
    void mesaiEkle(int saat);
    void bilgiYazdir();
}

class MaviYaka implements Calisan {
    private double saatlikUcret = 20.0;
    private int mesaiSaatleri = 0;

    @Override
    public double maasHesapla() {
        return saatlikUcret * 40 + mesaiSaatleri * (saatlikUcret * 1.5); 
    }

    @Override
    public void mesaiEkle(int saat) {
        this.mesaiSaatleri += saat;
    }

    @Override
    public void bilgiYazdir() {
        double normalMaas = saatlikUcret * 40;
        double toplamMaas = maasHesapla();
        System.out.println("Mavi Yaka Calisan Normal Maasi: " + normalMaas + " TL");
        System.out.println("Mesai Saatleri: " + mesaiSaatleri + " saat");
        System.out.println("Toplam Maas (Mesai Dahil): " + toplamMaas + " TL");
    }
}

class BeyazYaka implements Calisan {
    private double saatlikUcret = 50.0;
    private int mesaiSaatleri = 0;

    @Override
    public double maasHesapla() {
        return saatlikUcret * 40 + mesaiSaatleri * (saatlikUcret * 1.5); 
    }

    @Override
    public void mesaiEkle(int saat) {
        this.mesaiSaatleri += saat;
    }

    @Override
    public void bilgiYazdir() {
        double normalMaas = saatlikUcret * 40;
        double toplamMaas = maasHesapla();
        System.out.println("Beyaz Yaka Calisan Normal Maasi: " + normalMaas + " TL");
        System.out.println("Mesai Saatleri: " + mesaiSaatleri + " saat");
        System.out.println("Toplam Maas (Mesai Dahil): " + toplamMaas + " TL");
    }
}

public class TestCalisan {
    public static void main(String[] args) {
        // Mavi Yaka Çalışan Testi
        MaviYaka maviYaka = new MaviYaka();
        maviYaka.mesaiEkle(5); 
        maviYaka.bilgiYazdir(); 

        System.out.println();
        System.out.println();
        // Beyaz Yaka Çalışan Testi
        BeyazYaka beyazYaka = new BeyazYaka();
        beyazYaka.mesaiEkle(3);
        beyazYaka.bilgiYazdir();
    }
}

