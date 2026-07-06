public class Akademisyen extends  Uye{
    private String unvan;
    public Akademisyen(String name,String unvan,String TC){
        super(name,TC);
        this.unvan=unvan;
    }
    public String getUnvan(){
        return unvan;
    }
    public  void kitapTeslim(){

    }
    public   void kitapOduncAl(){

    }
    public  int izinVerilenGunSayisi(){
        return 21;
    }
}
