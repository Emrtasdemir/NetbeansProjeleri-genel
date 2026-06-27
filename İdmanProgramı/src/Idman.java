
public class Idman {

    private int burpee_sayisi;
    private int pushup_sayisi;
    private int situp_sayisi;
    private int squat_sayisi;

    public Idman(int burpee_sayisi, int pushup_sayisi, int situp_sayisi, int squad_sayisi) {
        this.burpee_sayisi = burpee_sayisi;
        this.pushup_sayisi = pushup_sayisi;
        this.situp_sayisi = situp_sayisi;
        this.squat_sayisi = squat_sayisi;
    }

    public int getBurpee_sayisi() {
        return burpee_sayisi;
    }

    public void setBurpee_sayisi(int burpee_sayisi) {
        this.burpee_sayisi = burpee_sayisi;
    }

    public void setPushup_sayisi(int pushup_sayisi) {
        this.pushup_sayisi = pushup_sayisi;
    }

    public void setSitup_sayisi(int situp_sayisi) {
        this.situp_sayisi = situp_sayisi;
    }

    public void setSquat_sayisi(int squat_sayisi) {
        this.squat_sayisi = squat_sayisi;
    }

    public int getPushup_sayisi() {
        return pushup_sayisi;
    }

    public int getSitup_sayisi() {
        return situp_sayisi;
    }

    public int getSquat_sayisi() {
        return squat_sayisi;
    }

    public void hareketYap(String hareketTuru, int sayi) {
        if (hareketTuru.equals("burpee")) {
            burpeeYap(sayi);
        } else if (hareketTuru.equals("pushup")) {
            pushupYap(sayi);
        } else if (hareketTuru.equals("situp")) {
            situpYap(sayi);
        } else if (hareketTuru.equals("squat")) {
            squatYap(sayi);
        } else {
            System.out.println("Gecersiz hareket..");
        }

    }

    public void burpeeYap(int sayi) {
        if (burpee_sayisi == 0) {
            System.out.println("Yapacak burpee kalmadi..");
        }
        if (burpee_sayisi - sayi < 0) {
            System.out.println("Hedeflediğin burpee geçtin Tebrikler!");
            burpee_sayisi = 0;
            System.out.println("kalan burpee:" + burpee_sayisi);
        } else {
            burpee_sayisi -= sayi;
            System.out.println("Kalan burpee sayisi: " + burpee_sayisi);
        }
    }

    public void pushupYap(int sayi) {
        if (pushup_sayisi == 0) {
            System.out.println("Yapacak pushup kalmadi..");
        }
        if (pushup_sayisi - sayi < 0) {
            System.out.println("Hedeflediğin pushup geçtin Tebrikler!");
            pushup_sayisi = 0;
            System.out.println("kalan pushup:" + pushup_sayisi);
        } else {
            pushup_sayisi -= sayi;
            System.out.println("Kalan pushup sayisi: " + pushup_sayisi);
        }
    }

    public void situpYap(int sayi) {
        if (situp_sayisi == 0) {
            System.out.println("Yapacak situp kalmadi..");
        }
        if (situp_sayisi - sayi < 0) {
            System.out.println("Hedeflediğin situp geçtin Tebrikler!");
            situp_sayisi = 0;
            System.out.println("kalan situp:" + situp_sayisi);
        } else {
            situp_sayisi -= sayi;
            System.out.println("Kalan situp sayisi: " + situp_sayisi);
        }
    }

    public void squatYap(int sayi) {
        if (squat_sayisi == 0) {
            System.out.println("Yapacak squat kalmadi..");
        }
        if (squat_sayisi - sayi < 0) {
            System.out.println("Hedeflediğin squat geçtin Tebrikler!");
            squat_sayisi = 0;
            System.out.println("kalan squat:" + squat_sayisi);
        } else {
            squat_sayisi -= sayi;
            System.out.println("Kalan squat sayisi: " + squat_sayisi);
        }

    }

    public boolean idmanBittiMi() {
        return (burpee_sayisi == 0) && (situp_sayisi == 0) && (pushup_sayisi == 0) && (squat_sayisi == 0);
    }
}
