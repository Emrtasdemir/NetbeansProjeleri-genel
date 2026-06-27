public class FaizliHesap implements Hesap {
    private double bakiye;
    private double faizOrani;

    public FaizliHesap(double bakiye, double faizOrani) {
        this.bakiye = bakiye;
        this.faizOrani = faizOrani;
    }

    @Override
    public void paraYatir(double miktar) {
        bakiye += miktar;
        System.out.println(miktar + " TL yatırıldı. Güncel bakiye: " + bakiye);
    }

    @Override
    public void paraCek(double miktar) {
        if (bakiye >= miktar) {
            bakiye -= miktar;
            System.out.println(miktar + " TL çekildi. Güncel bakiye: " + bakiye);
        } else {
            System.out.println("Yetersiz bakiye.");
        }
    }

    @Override
    public double bakiyeGoster() {
        return bakiye;
    }

    public void faizHesapla() {
        double faiz = bakiye * faizOrani / 100;
        bakiye += faiz;
        System.out.println("Faiz hesaplandı: " + faiz + " TL. Güncel bakiye: " + bakiye);
    }

    @Override
    public void paraTransferi(Hesap hedefHesap, double miktar) {
        if (bakiye >= miktar) {
            bakiye -= miktar;
            hedefHesap.paraYatir(miktar);
            System.out.println(miktar + " TL transfer edildi. Güncel bakiye: " + bakiye);
        } else {
            System.out.println("Yetersiz bakiye.");
        }
    }
}

