
package fabrika;


public class Calisan {
    static int calisanSayisi = 250; // static komutu nesne oluşturmadan da ulaşılabilir 
    
    String isim;
    String soyad;
    String baslamaYili;
    String bolum;
    double maas;
    
static void calisanSayisi(){ //sınıf metodur ve dırek sınıfı ılgılendıren bı metotdur
    System.out.println("Calisan Sayisi: "+calisanSayisi);
}    
    
public void bilgileriGöster(){ //örnek metodur nesne olusturup nesne uzerınden cagırmak gerekir
        System.out.println("Bilgiler: "+isim+" "+soyad+"\n"+baslamaYili+"\n"+bolum+"\n"+maas );
    }
    
    public static void main(String[] args) {
     Calisan c1 = new Calisan();
     c1.baslamaYili ="2011";
     c1.bolum = "Yazilim";
     c1.isim = "Emir";
     c1.soyad = "Tasdemir";
     c1.maas = 3500;
     /*   System.out.println("isim: " + c1.isim);
        System.out.println(c1.soyad);
        System.out.println(c1.baslamaYili);
        System.out.println(c1.bolum);
        System.out.println(c1.maas); */
       
     c1.bilgileriGöster(); //hepsini metoda yazdırıp metodu cagırp yazdırdık
     Calisan.calisanSayisi();
        
        //calisanSayisi nı static ile oluşturdugumuz ıcın nesne olusturmamıza gerek kalmadı
        //System.out.println(Calisan.calisanSayisi);
    }
    
}
