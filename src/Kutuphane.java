import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

public class Kutuphane {
   private ArrayList<Kitap> kitaplar=new ArrayList<>();
   private ArrayList<Uye> uyeler=new ArrayList<>();
   public void iadeAl(Kitap kitap,Uye uye){
    long gecenGun= ChronoUnit.DAYS.between(kitap.getOduncAlmaTarihi(), LocalDate.now());
    if(gecenGun>uye.izinVerilenGunSayisi()){
        uye.gecGetirdi();
    }
    kitap.iadeAl();
   }
   public void kitapEkle(Kitap kitap){
       kitaplar.add(kitap);

   }
   public void uyeEkle(Uye uye){

       uyeler.add(uye);
   }
   public Kitap kitapAra(String isbn){
       for(int i=0;i< kitaplar.size();i++){
           Kitap k=kitaplar.get(i);

           if(k.getISBN().equals(isbn)){
               return  k;
           }


       }
       return null;
   }
   public Uye uyeAra(String tc){
       for(int i=0;i< uyeler.size();i++)      {
           Uye uye=uyeler.get(i);
           if(uye.getTC().equals(tc))      {
               return uye;
           }
       }
       return null;
   }
   public void kitapListele(){
       for(int i=0;i< kitaplar.size();i++){
           Kitap k=kitaplar.get(i);
           System.out.println("BASLIK: "+k.getBaslik()+" ISBN: "+k.getISBN());
       }
   }
   public void uyeListele() {
       for(int i=0;i< uyeler.size();i++)                       {
           Uye uye=uyeler.get(i);
           System.out.println("ISIM: "+uye.getIsim()+" TC: "+uye.getTC());
       }
   }
   public void oduncVer(Kitap kitap,Uye uye){
if(kitap.isMusaitMi()&&!uye.isYasakli()&&uye.oduncAlinanKitapSayisi()< uye.maxKitapSayisi()){
    kitap.oduncVer();
    uye.kitapOduncAl(kitap);
}
else {
    System.out.println("ODUNC VERME ISLEMI BASARISIZ!");
}
   }


}
