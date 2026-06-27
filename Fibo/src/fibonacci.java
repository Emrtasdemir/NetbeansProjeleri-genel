
public class fibonacci {
    public static int fibonacci(int n) {
        if(n == 0){
            return 0 ; 
        }
        if (n == 1) {
            return 1;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
}
    public static void main(String[] args) {
         fibonacci(6);
        System.out.println("Sonuc: " + fibonacci(6) );
    }
}
// 0 1 1 2 3 5 8 13 21 34 55 ...

 /* Özyineleme, bir problemi alt problemlere bölerek çözme yöntemidir.
Temel Durum ve Küçük Adım olmak üzere iki yapı taşına sahiptir.
Matematiksel ve veri yapıları problemlerinde sıkça kullanılır.
Aşırı özyineleme, bellek sorunlarına neden olabilir. Bu yüzden dikkatli olunmalıdır.
kodu daha anlaşılır yapar */ 