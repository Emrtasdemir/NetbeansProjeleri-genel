
class Arac {
    public void hareketEt() {
        System.out.println("Arac hareket ediyor..");
    }
}

class Araba extends Arac {
    public void otomatikCam() {
        System.out.println("Arabada otoamtik cam ozelligi var..");
    }
}

class Otobus extends Arac {
    public void manuelCam() {
        System.out.println("Otobuste manuel cam ozelligi var..");
    }
}

class Bisiklet extends Arac {
    public void cam() {
        System.out.println("Bisiklette cam ozelligi yok..");
    }
}

public class Test {

    public static void main(String[] args) {
        Arac arac1 = new Araba();
        Arac arac2 = new Otobus();
        Arac arac3 = new Bisiklet();

        Test.testArac(arac1);
        Test.testArac(arac2);
        Test.testArac(arac3);
    }

    public static void testArac(Arac arac) {
        arac.hareketEt();

        if (arac instanceof Araba araba) {
            araba.otomatikCam();
        }
        if (arac instanceof Otobus otobus) {
            otobus.manuelCam();
        }
        if (arac instanceof Bisiklet bisiklet) {
            bisiklet.cam();
        }
    }
}
