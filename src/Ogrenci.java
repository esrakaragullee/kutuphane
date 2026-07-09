public class Ogrenci extends Uye {
    private String bolum;

    public Ogrenci(String name, String bolum, String TC) {
        super(name, TC);
        this.bolum = bolum;
    }

    public String getBolum() {
        return bolum;
    }

    public int izinVerilenGunSayisi() {
        return 15;
    }

    public int maxKitapSayisi() {
        return 2;
    }
}