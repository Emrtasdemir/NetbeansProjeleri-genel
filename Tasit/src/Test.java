
/*Örnek 1: Taşıt ve Alt Sınıflar
Bir Tasit arayüzü oluşturun ve içinde yakitTuketimi() ve hareketEt() metotlarını tanımlayın.
Bisiklet ve Motor adlı iki sınıf oluşturun ve bu arayüzü gerçekleştirin. Bisiklet sınıfında yakıt
tüketimi sıfır olarak ayarlansın, Motor sınıfında ise 3 litre/100 km olarak ayarlansın. Bir TestTasit
sınıfı oluşturup her iki sınıf için nesneler yaratın ve metodları çağırın. */ 

interface Tasit{
    void yakitTüketimi();
    void hareketEt();
    
}
class Bisiklet implements Tasit{
    
    public void yakitTüketimi(){
        
       System.out.println ("Yakit tuketimi = 0 km/saat");
    }
    public void hareketEt(){
        System.out.println("Bisiklet hareket ediyor..");
    }
   
    
}
class Motor implements Tasit{
       private int litre;
       private int km;
    Motor(int litre , int km) {
        this.km = km;
        this.litre = litre;
    }
    
   public void yakitTüketimi(){
       if (km <= 0) {
           System.out.println("Km 0 olamaz.  yanlis girdi...");
       }else{
           double tüketim = (litre * 100 / km);
       System.out.println("Yakit Tüketimi:  " + tüketim +" litre / 100km");
       }
      
       
   }
   public void hareketEt(){
       System.out.println("Motor hareket ediyor..");
   }
    
    
}
 public class Test{
     public static void main(String[] args) {
         
         Motor m= new Motor(3,100);
         m.yakitTüketimi();
         m.hareketEt();
         
         System.out.println();
         
         Bisiklet b = new Bisiklet();
         b.yakitTüketimi();
         b.hareketEt();
         
         
     }
 }
