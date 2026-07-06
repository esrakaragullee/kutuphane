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

}
