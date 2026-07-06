public class Ogrenci extends Uye {
    private String bolum;

    public Ogrenci(String name,String bolum,String TC){
        super(name,TC);
        this.bolum=bolum;
    }
    public String getBolum(){
        return bolum;
    }
    public  void kitapTeslim(){

    }
    public   void kitapOduncAl(){

    }
    public  int izinVerilenGunSayisi(){
        return 15;
    }
}
