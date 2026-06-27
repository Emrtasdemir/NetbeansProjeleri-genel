public class KrediHesabi implements Hesap {
    private double krediLimiti;
    private double borc;

    public KrediHesabi(double krediLimiti) {
        this.krediLimiti = krediLimiti;
        this.borc = 0;
    }

    @Override
    public void paraYatir(double miktar) {
        borc -= miktar;
        if (borc < 0) borc = 0;
        System.out.println(miktar + " TL yatırıldı. Güncel borç: " + borc);
    }

    @Override
    public void paraCek(double miktar) {
        if (borc + miktar <= krediLimiti) {
            borc += miktar;
            System.out.println(miktar + " TL çekildi. Güncel borç: " + borc);
        } else {
            System.out.println("Kredi limiti aşıldı.");
        }
    }

    @Override
    public double bakiyeGoster() {
        return krediLimiti - borc;
    }

    @Override
    public void paraTransferi(Hesap hedefHesap, double miktar) {
        if (borc + miktar <= krediLimiti) {
            borc += miktar;
            hedefHesap.paraYatir(miktar);
            System.out.println(miktar + " TL başarıyla transfer edildi. Güncel borç: " + borc);
        } else {
            System.out.println("Kredi limiti aşıldı. Transfer gerçekleştirilemedi.");
        }
    }
}

