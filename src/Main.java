
import java.util.Scanner;

public class Main {
   public  static void main(String[] args) {
       Kutuphane kutuphane=new Kutuphane();
       Scanner scanner=new Scanner(System.in);
while (true){
    System.out.println("1-uye ekle");
    System.out.println("2-kitap ekle");
    System.out.println("3-odunc ver");
    System.out.println("4-kitap listele");
    System.out.println("5-uye listele");
    System.out.println("6-kitap ara");
    System.out.println("7-uye ara");
    System.out.println("8-iade al");
    int secim=scanner.nextInt();
    scanner.nextLine();
    switch (secim){
        case 1:

            System.out.println("AKADEMISYEN ICIN  1,OGRENCI ICIN 2'YI TUSLAYIN");
            int uyeTuru=scanner.nextInt();
            scanner.nextLine();
            switch (uyeTuru){
                case 1: System.out.println("ISIM:");
                    String isim=scanner.nextLine();
                    System.out.println("TC:");
                    String TC=scanner.nextLine();
                    System.out.println("UNVAN:");
                    String unvan=scanner.nextLine();
                    Akademisyen yeniakademisyen=new Akademisyen(isim,unvan,TC);
                    kutuphane.uyeEkle(yeniakademisyen);
                    break;

                case 2: System.out.println("ISIM:");
                    String isim2=scanner.nextLine();
                    System.out.println("TC:");
                    String TC2=scanner.nextLine();
                    System.out.println("BOLUM:");
                    String bolum=scanner.nextLine();
                    Ogrenci yeniogrenci=new Ogrenci(isim2,bolum,TC2);
                    kutuphane.uyeEkle(yeniogrenci);
                    break;


            }
break;
        case 2:
            System.out.println("YAZAR:");
            String yazar=scanner.nextLine();
            System.out.println("BASLIK:");
            String baslik=scanner.nextLine();
            System.out.println("ISBN:");
            String isbn=scanner.nextLine();
            System.out.println("YAYINEVI:");
            String yayinevi=scanner.nextLine();
            System.out.println("SAYFA SAYISI:");
            int sayfaSyisi=scanner.nextInt();
            Kitap yenikitap=new Kitap(baslik,yazar,yayinevi,sayfaSyisi,isbn);
            kutuphane.kitapEkle(yenikitap);

break;

        case 4:kutuphane.kitapListele();
break;
       case 5:kutuphane.uyeListele();
break;





    }

}
    }


}