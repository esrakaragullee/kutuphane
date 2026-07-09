public class Akademisyen extends  Uye {
    private String unvan;

    public Akademisyen(String name, String unvan, String TC) {
        super(name, TC);
        this.unvan = unvan;
    }

    public String getUnvan() {
        return unvan;
    }

    public int izinVerilenGunSayisi() {
        return 21;
    }


    public int maxKitapSayisi() {
        return 3;
    }
}