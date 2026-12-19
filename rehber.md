# Proje Rehberi

Projede ne var, ne yapıldı, neyi nerede bulursun? Kısa özet burada, ayrıntılı anlatım [ogrenme.md](ogrenme.md) dosyasında.

## Ne arıyorsun?

| Aradığın | Nerede? |
|---|---|
| Projenin tanıtımı ve çalıştırma | [README.md](README.md) |
| Kodun satır satır anlatımı | [ogrenme.md](ogrenme.md#kodun-satır-satır-anlatımı) |
| Ders konuları kodda nerede | [ogrenme.md](ogrenme.md#dersteki-konular-kodda-nerede) |
| Sunumda çıkabilecek sorular | [ogrenme.md](ogrenme.md#sunumda-sorulabilecek-sorular) |
| UML diyagramı | [PDF](UML_Sinif_Diyagrami.pdf), [resim](UML_Diyagrami.png) |
| Kodlar | [src](src) klasörü |

## Ödevde istenenler ve yapılanlar

| İstenen | Nerede yapıldı? |
|---|---|
| Gönderici ve alıcı ekleme | `GorevliMenu`, `KisiKayitlari` |
| Benzersiz takip numarasıyla kargo oluşturma | `Kargo` içindeki `sayac` |
| Takip numarasıyla sorgulama | `KargoServisi` içindeki `kargoBul()` |
| Görevlinin durum güncellemesi | `GorevliMenu`, `Kargo` içindeki `durumGuncelle()` |
| Hareketlerin log olarak tutulması ve gösterilmesi | `KargoHareketi`, `hareketleriGoster()` |
| Farklı kullanıcı rolleri | `GorevliMenu`, `MusteriMenu` |
| Gönderici ve alıcının sadece görüntüleyebilmesi | `KargoSorgulama`, `KargoBilgisi` |
| Konsol tabanlı uygulama | `Konsol`, `Main` |
| Kapsülleme | `private` alanlar |
| Kalıtım | `Kisi`, `Kargo`, `Menu` ve alt sınıfları |
| Çok biçimlilik | `ucretHesapla()`, `bilgileriGoster()` |
| Soyutlama | Üç abstract sınıf, dört arayüz |
| UML sınıf diyagramı | `UML_Sinif_Diyagrami.pdf` |

## Ek özellikler

Proje formunda istenmeyen ama programda olan özellikler.

| Özellik | Ne yapıyor? | Nerede? |
|---|---|---|
| Kargo türleri | Kargo standart veya hızlı olarak oluşturulur | `StandartKargo`, `HizliKargo` |
| Ücret hesaplama | Kilo ve türe göre ücreti hesaplar | `ucretHesapla()` |
| Öncelik notu | Hızlı kargo oluşunca öncelikli olduğunu yazar | `HizliKargo` içindeki `oncelikNotuGoster()` |
| Görevli şifresi | Görevli menüsüne herkesin girmesini engeller | `KargoGorevlisi` içindeki `sifreDogruMu()` |
| İade | Teslim edilemeyen kargo iade edilir | `KargoDurumu.IADE_EDILDI` |
| Durum kilidi | Teslim veya iade edilen kargonun durumu bir daha değişmez | `Kargo` içindeki `islemiBittiMi()` |
| Hatalı giriş kontrolü | Harf yazılınca veya boş bırakılınca program çökmez, tekrar sorar | `Konsol` |

## Hangi dosya ne işe yarıyor?

| Ne? | Dosya | Anlatımı |
|---|---|---|
| Ortak kişi bilgileri | [`Kisi.java`](src/Kisi.java) | [anlatım](ogrenme.md#1-kisijava) |
| Gönderici | [`Gonderici.java`](src/Gonderici.java) | [anlatım](ogrenme.md#2-gondericijava) |
| Alıcı | [`Alici.java`](src/Alici.java) | [anlatım](ogrenme.md#3-alicijava) |
| Görevli ve şifre kontrolü | [`KargoGorevlisi.java`](src/KargoGorevlisi.java) | [anlatım](ogrenme.md#4-kargogorevlisijava) |
| Kargonun bilgileri, takip numarası, durumu | [`Kargo.java`](src/Kargo.java) | [anlatım](ogrenme.md#8-kargojava) |
| Standart kargo ücreti | [`StandartKargo.java`](src/StandartKargo.java) | [anlatım](ogrenme.md#9-standartkargojava) |
| Hızlı kargo ücreti | [`HizliKargo.java`](src/HizliKargo.java) | [anlatım](ogrenme.md#10-hizlikargojava) |
| Durum isimleri | [`KargoDurumu.java`](src/KargoDurumu.java) | [anlatım](ogrenme.md#5-kargodurumujava) |
| Log kaydı | [`KargoHareketi.java`](src/KargoHareketi.java) | [anlatım](ogrenme.md#6-kargohareketijava) |
| Kargoları saklama, arama, güncelleme | [`KargoServisi.java`](src/KargoServisi.java) | [anlatım](ogrenme.md#13-kargoservisijava) |
| Kişileri saklama | [`KisiKayitlari.java`](src/KisiKayitlari.java) | [anlatım](ogrenme.md#15-kisikayitlarijava) |
| Menülerin ortak kısmı | [`Menu.java`](src/Menu.java) | [anlatım](ogrenme.md#17-menujava) |
| Görevli menüsü | [`GorevliMenu.java`](src/GorevliMenu.java) | [anlatım](ogrenme.md#19-gorevlimenujava) |
| Gönderici ve alıcı menüsü | [`MusteriMenu.java`](src/MusteriMenu.java) | [anlatım](ogrenme.md#18-musterimenujava) |
| Klavyeden okuma | [`Konsol.java`](src/Konsol.java) | [anlatım](ogrenme.md#16-konsoljava) |
| Programın başlangıcı | [`Main.java`](src/Main.java) | [anlatım](ogrenme.md#20-mainjava) |
| Kargoyu sadece görüntüleme (arayüz) | [`KargoBilgisi.java`](src/KargoBilgisi.java) | [anlatım](ogrenme.md#7-kargobilgisijava) |
| Takip numarasıyla bulma (arayüz) | [`KargoSorgulama.java`](src/KargoSorgulama.java) | [anlatım](ogrenme.md#11-kargosorgulamajava) |
| Kargo ekleme ve güncelleme (arayüz) | [`KargoIslemleri.java`](src/KargoIslemleri.java) | [anlatım](ogrenme.md#12-kargoislemlerijava) |
| Kişi ekleme ve listeleme (arayüz) | [`KisiIslemleri.java`](src/KisiIslemleri.java) | [anlatım](ogrenme.md#14-kisiislemlerijava) |

## Aklında olsun

- Görevli şifresi: `1234`
- Ağırlık noktayla yazılır: `2.5`
- Kayıtlar program kapanınca silinir.
- Kod değişirse UML ve `ogrenme.md` de güncellenmeli.
