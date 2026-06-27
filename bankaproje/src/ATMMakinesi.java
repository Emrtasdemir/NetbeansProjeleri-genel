public class ATMMakinesi {
    private Musteri musteri;

    public ATMMakinesi(Musteri musteri) {
        this.musteri = musteri;
    }

    public void bakiyeSorgula() {
        System.out.println("Bakiye: " + musteri.getHesap().bakiyeGoster());
    }

    public void paraCek(double miktar) {
        musteri.getHesap().paraCek(miktar);
    }
}

