# Kargo Takip ve Yönetim Sistemi

Nesneye Yönelik Programlama Laboratuvarı dersi dönem projesi. Java ile geliştirilmiş, konsol üzerinden çalışan bir kargo takip uygulamasıdır.

## Ne yapar?

- Gönderici ve alıcı bilgilerini kaydeder.
- Her kargoya benzersiz bir takip numarası verir.
- Standart ve hızlı kargo için ücreti hesaplar.
- Kargonun durumunu günceller ve her hareketi tarihiyle kaydeder.
- Takip numarasıyla kargonun durumunu ve hareket geçmişini gösterir.
- Kayıtları dosyaya yazar, program kapanıp açılınca kaldığı yerden devam eder.

## Kullanıcı rolleri

| Rol | Yapabildikleri |
|---|---|
| Kargo görevlisi | Kişi ekleme, kargo oluşturma, durum güncelleme, sorgulama |
| Gönderici ve alıcı | Takip numarasıyla sorgulama, hareket geçmişini görme |

## Çalıştırma

Bilgisayarda Java (JDK) kurulu olmalıdır.

```
cd src
javac -encoding UTF-8 *.java
java Main
```

Görevli girişi için şifre: `1234`

Kayıtlar, programın çalıştırıldığı klasörde `gondericiler.dat`, `alicilar.dat` ve `kargolar.dat` dosyalarında tutulur. Baştan başlamak için bu dosyalar silinir.

## UML sınıf diyagramı

![UML sınıf diyagramı](UML_Diyagrami.png)

[PDF olarak aç](UML_Sinif_Diyagrami.pdf)
