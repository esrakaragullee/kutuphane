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
