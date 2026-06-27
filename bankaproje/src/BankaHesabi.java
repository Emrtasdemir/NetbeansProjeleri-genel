public class BankaHesabi implements Hesap {
    private double bakiye;

    public BankaHesabi(double bakiye) {
        this.bakiye = bakiye;
    }

    @Override
    public void paraYatir(double miktar) {
        if (miktar > 0) {
            bakiye += miktar;
            System.out.println(miktar + " TL yatırıldı. Güncel bakiye: " + bakiye);
        } else {
            System.out.println("Geçersiz miktar.");
        }
    }

    @Override
    public void paraCek(double miktar) {
        if (miktar > 0 && bakiye >= miktar) {
            bakiye -= miktar;
            System.out.println(miktar + " TL çekildi. Güncel bakiye: " + bakiye);
        } else {
            System.out.println("Yetersiz bakiye veya geçersiz miktar.");
        }
    }

    @Override
    public double bakiyeGoster() {
        return bakiye;
    }

    @Override
    public void paraTransferi(Hesap hedefHesap, double miktar) {
        if (miktar <= bakiye) {
            bakiye -= miktar;
            hedefHesap.paraYatir(miktar);
            System.out.println(miktar + " TL başarıyla transfer edildi. Güncel bakiye: " + bakiye);
        } else {
            System.out.println("Yetersiz bakiye. Transfer gerçekleştirilemedi.");
        }
    }
}

