import java.time.LocalDate;

public class Kitap {
    private String yazar;
    private String baslik;
    private String yayinevi;
    private int sayfaSayisi;
    private String ISBN;
    private boolean musaitMi;
    private LocalDate oduncAlmaTarihi;
    public Kitap(String baslik,String yazar,String yayinevi,int sayfaSayisi,String ISBN){
        this.baslik=baslik;
        this.ISBN=ISBN;
        this.sayfaSayisi=sayfaSayisi;
        this.yazar=yazar;
        this.yayinevi=yayinevi;
        this.musaitMi=true;
    }
    public LocalDate getOduncAlmaTarihi(){
        return oduncAlmaTarihi;
    }
    public String getBaslik(){
        return baslik;
    }
    public String getISBN(){
        return ISBN;
    }
    public int getSayfaSayisi(){
        return sayfaSayisi;
    }
    public String getYazar(){
        return yazar;
    }

    public String getYayinevi(){
        return yayinevi;
    }

    public boolean isMusaitMi(){
       return musaitMi;
    }
    public void oduncVer(){
        this.musaitMi=false;
        this.oduncAlmaTarihi=LocalDate.now();
    }
    public void iadeAl(){
        this.musaitMi=true;
    }
    public String toString(){
        return baslik+" "+yazar+" ";
    }
}
