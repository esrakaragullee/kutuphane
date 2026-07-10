#KÜTÜPHANE YÖNETİM SİSTEMİ
Bilgisayar Mühendisliği 1. sınıf yaz döneminde, OOP prensiplerini 
pekiştirmek amacıyla geliştirdiğim bir konsol tabanlı kütüphane 
otomasyon projesi. Proje hâlâ geliştirme aşamasında.

## Geliştirme Süreci
##1.Gün:6 Temmuz 2026
*Bugün projemde sınıflarımı oluşturdum ve field eklemelerimi yaptım.
*Ödünç verme ve iade alma kısımlarını yazdım,izn verilen gün sayısı ve geçen gün arasındaki farktan yararlanarak geç getirme kısımlrını oluşturdum.
*Bunu yaparken de javada bulunan tarih ile ilgili sınıf paketlerini kullandım.
*Izin verilen gün sayısı da öğrenci ve akademisyen için farklı olduğundan bunları parent class da abstract metot olarak oluşturdum ve alt sınıflarda akademisyen ve öğrenci için ayrı ayrı overide ettim.
*Daha sonra ise geç getirme sayısı 2 ye eşit veya daha fazla olursa üyeler için 3 ay boyunca kitap alma yasak olacağından bunun ıcın ayrıdan bır metot ve fıeld oluşturdum.
*Veri güvenliği açısından tüm verilerimi private olarak oluşturdum.

##2.Gün:7 Temmuz 2026
*Bugün projeme kitap ekleme,üye ekleme ve kitap listeleme metotlarını  ekledim.Ayrıca toString yapısının ne olduğunu öğrendim.
*Kitap arama metotunu da ekledim ve bu metotu yazarken .equals() yapısını kullanarak aranan kitabın bulunup bulunmadığının anlaşılmasını sağladım.

##3.Gün:9 Temmuz 2026
*Bugun projemde kitap teslim ve kitap ödünç alma metotlarını sadece üye sınıfında bırakarak düzeltme yaptım çünkü bunlar hem öğrenci için hem de akademisyenler için ortaktı.
*Daha sonra üye sınıfıma üyelerde yasak olup olmadığını gösteren isYasaklı diye bir metot ekledim.
*Üye sınıfında ödünç alınan kitapların oluşturduğu bir arraylist oluşturdum ve ödünç alınan kitap sayısına bu array'in size'ından ulaştım.
*Uye sınıfında max kitap sayısı oluşturdum ve akademisyen ve öğrenci için kendilerine göre override ettim.
*Kütüphane sınıfına ödünç verme metotunu ekledim.

##4.Gün: 10 Temmuz 2026
*Bugün projemdeki kütüphane sınıfına üye listeleme ve üye arama metotlarını ekledim.
*Switch case yapılarını kurdum ve üye ekleme kısmı için  iç içe switch case kullandım.Akademisyen için 1 ,öğrenci için 2 nin seçilmesi gerektiğini belirttim.
*Projemin main sınıfının bir kısmını yazdım.

