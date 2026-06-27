package kabarcıksıralama;

import java.util.Arrays;
import java.util.Random;

public class Sorting {
    int[] dizi; 
     
    public Sorting(int[] d){
         dizi = d;
    }
    
    public void BubbleSort(){
        int gecici = 0;
        
        boolean isSwapped = true;
        
        for(int i = 0; i < dizi.length && isSwapped ; i++) {
            isSwapped = false;
            
            for(int j = 0; j < (dizi.length - 1) - i ; j++) {
                if(dizi[j] > dizi[j+1]) {
                    gecici = dizi[j];
                    dizi[j] = dizi[j+1];
                    dizi[j+1] = gecici;
                    isSwapped= true;
                }
            }
        }
    }
    public void yazdir(){
        System.out.println(Arrays.toString(dizi));
    }

    public static void main(String[] args) {
        int[] d = new int[10];
        
        Random r = new Random();
        
        for(int i=0 ; i<10 ; i++){
            d[i] = r.nextInt(100);
            }
            Sorting s = new Sorting(d);
            
            s.yazdir();
            
            s.BubbleSort();
            s.yazdir();
        
    }
}
