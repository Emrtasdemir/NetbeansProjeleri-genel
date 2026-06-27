

import javax.print.attribute.standard.MediaSizeName;



public class calisan {
    private String isim;
    private int maas;
    private String departman;
    
    public calisan(int maas, String isim, String departman){
        this.isim = isim;
        this.maas = maas;
        this.departman = departman;
    }
    
    public String getIsim() {
        return isim;
    }
    
    public String getDepartman() {
        return departman;
    }
    
    public int getMaas() {
        return maas;
    }
    
    public void setMaas(int maas) {
        if (maas < 0) {
            System.out.println("Maas Hatali.");
        } else {
            this.maas = maas;
        }
    }
    
    public static double maashesaplama(calisan calisan1, calisan calisan2, calisan calisan3) {
        double toplamMaas = calisan1.getMaas() + calisan2.getMaas() + calisan3.getMaas();
        return toplamMaas / 3;
    }
     @Override
    public String toString() {
        return "Isim: " + isim + "  Departman: " + departman + "   Maas: " + maas;
    }
    public static void main(String[] args) {
        calisan calisan1 = new calisan(20000, "Emir", "Yazilim");
        calisan calisan2 = new calisan(19999, "Nujinda", "Hukuk");
        calisan calisan3 = new calisan(35000, "Net", "Sporcu");
        
        double ortMaas = maashesaplama(calisan1, calisan2, calisan3);
        System.out.println("Calisan Bilgileri:");
        System.out.println(calisan1);
        System.out.println(calisan2);
        System.out.println(calisan3);
        System.out.println("Maas ortalamasi: " + ortMaas);
        
    }
}
