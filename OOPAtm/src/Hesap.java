
public class Hesap {
    private String isim;
    private String parola;
    private int bakiye;

    //constructor
    public Hesap(String isim, String parola , int bakiye){
        this.isim=isim;
        this.parola=parola;
        this.bakiye =bakiye; 

    }
    //get/ set metotlari
    public void setIsim(){
        this.isim=isim;
    }
    public String getIsim(String isim){
        return isim;
    }
    public void setParola(){
        this.parola=parola;
    }
    public String getParola(String parola){
        return parola;
    }
    public void setBakiye(int bakiye){
        this.bakiye=bakiye;
    }
    public int getBakiye(){
        return bakiye;
    }
    
    //ekstra 2 fonksiıyon (paraYatir , paraCek)
    public void paraCek(int miktar){
        if (bakiye < miktar) {
            System.out.println("Bakiye Yetersiz.!");
        }if (miktar > 1500) {
            System.out.println("Max. Para Cekme miktari : 1500");
        }else{
            bakiye -= miktar;
            System.out.print("Bakiyeniz: " + bakiye);
        }
    }
    public void paraYatir(int miktar){
            bakiye += miktar;
            System.out.print("Bakiyeniz: " +bakiye);
        }

    
}
