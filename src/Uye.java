public abstract class Uye {
    private String isim;
    private  String TC;
    private boolean yasakli=false;
    private  int gecGetirmeSayisi=0;

    public Uye(String isim,String TC){
        this.isim=isim;
        this.TC=TC;
    }
    public String getIsim(){
        return isim;
    }
    public String getTC(){
        return TC;
    }
public int getGecGetirmeSayisi(){
        return gecGetirmeSayisi;
}
public void gecGetirdi(){
        gecGetirmeSayisi++;
        if(gecGetirmeSayisi>=2){
            this.yasakli=true;
        }
}
    public abstract int izinVerilenGunSayisi();
    public abstract void kitapTeslim();
    public abstract  void kitapOduncAl();


}
