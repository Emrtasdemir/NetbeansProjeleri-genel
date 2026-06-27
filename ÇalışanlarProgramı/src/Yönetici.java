
public class Yönetici extends Calisan{
    private int sorumlu_kisi_sayisi;
    public Yönetici(String ad, String soyad, int id, int sorumlu__kisi_sayisi) {
        super(ad, soyad, id);
        this.sorumlu_kisi_sayisi=sorumlu_kisi_sayisi;
        
    }
    @Override
    public void bilgiGöster(){
        super.bilgiGöster();
        System.out.println("Yöneticinin sorumlu olduğu kisi sayisi:");
    }
    public void zamYap(int zamMiktari){
        System.out.println(getAd() + " Calisanlara " + zamMiktari + " TL kadar zam yapiyor" );
                   
    }
}
