import java.util.Scanner;

class Sarki {
    String ad;
    String sanatci;
    String tur;
    int sure;
    Sarki sonraki; 

    public Sarki(String ad,String sanatci,String tur,int sure){
        this.ad =ad;
        this.sanatci = sanatci;
        this.tur = tur;
        this.sure =sure;
        this.sonraki = null;
    }
}
   class MP3Calar {
         Sarki ilk; 

       public void sarkiEkle() {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Şarkı adı: ");
        String ad = scanner.nextLine();
        
        System.out.print("sanatçı: ");
        String sanatci = scanner.nextLine();
        
        System.out.print("tür: ");
        String tur = scanner.nextLine();
        
        System.out.print("süre: ");
        int sure = scanner.nextInt();
        scanner.nextLine(); 

        Sarki yeniSarki = new Sarki(ad, sanatci, tur, sure);

        if (ilk == null) {
            ilk = yeniSarki;
        } else{
            Sarki temp = ilk;
            while (temp.sonraki != null) {
                   temp = temp.sonraki;
            }
            temp.sonraki = yeniSarki;
        }
        System.out.println(ad + " eklendi.");
    }
    public void sarkiSil() {
        if (ilk == null) {
            System.out.println("Liste boş.");
            return;
        }

        Scanner scanner = new Scanner(System.in);
        System.out.print("Silmek istediğiniz şarkı adı: ");
        String ad = scanner.nextLine();

        if (ilk.ad.equals(ad)) {
            ilk = ilk.sonraki;
            System.out.println(ad + " silindi.");
            return;
        }

        Sarki temp = ilk;
        while (temp.sonraki != null && !temp.sonraki.ad.equals(ad)) {
            temp = temp.sonraki;
        }
        if (temp.sonraki == null) {
            System.out.println(ad + " bulunamadı.");
        } else {
            temp.sonraki = temp.sonraki.sonraki;
            System.out.println(ad + " silindi.");
        }
    }
    public void sarkiListele() {
        Sarki temp = ilk;
        if (temp == null) {
            System.out.println("Şarkı listesi boş.");
            return;
        }
        System.out.println("Şarkı Listesi:");
        while (temp != null) {
            System.out.println("Ad: " + temp.ad + ", Sanatçı: " + temp.sanatci + ", Tür: " + temp.tur + ", Süre: " + temp.sure + " saniye");
            temp = temp.sonraki;
        }
    }
}
public class Main {
    public static void main(String[] args) {
        MP3Calar mp3Calar = new MP3Calar();
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            System.out.println("1.Sarkı ekle");
            System.out.println("2.Şarkı sil");
            System.out.println("3.Sarkıları listele");
            
            System.out.print("Seçim: ");
            int secim = scanner.nextInt();
            scanner.nextLine(); 
            
            if (secim == 1) {
                mp3Calar.sarkiEkle();
            } else if (secim == 2) {
                mp3Calar.sarkiSil();
            } else if (secim == 3) {
                mp3Calar.sarkiListele();
            } else {
                System.out.println("Geçersiz secim.");
            }
        }
    }
}

