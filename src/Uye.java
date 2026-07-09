import java.util.ArrayList;

public abstract class Uye {
    private String isim;
    private  String TC;
    private boolean yasakli=false;
    private  int gecGetirmeSayisi=0;

    public Uye(String isim,String TC){
        this.isim=isim;
        this.TC=TC;
    }
private ArrayList<Kitap>oduncAlinanKitaplar=new ArrayList<>();
    public   void kitapOduncAl(Kitap kitap){
        oduncAlinanKitaplar.add(kitap);
    }
    public void kitapTeslim(Kitap kitap){
        oduncAlinanKitaplar.remove(kitap);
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

    public boolean isYasakli() {
        return yasakli;
    }
    public int oduncAlinanKitapSayisi(){
        return oduncAlinanKitaplar.size();
    }

    public abstract int izinVerilenGunSayisi();
    public abstract int maxKitapSayisi();




}
