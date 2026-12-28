# Proje Rehberi

Projede ne var, ne yapıldı, neyi nerede bulursun?

> Kodun ayrıntılı anlatımı için [ogrenme.md](ogrenme.md) dosyasına bak.

## İçindekiler

1. [Ne arıyorsun?](#ne-arıyorsun)
2. [Ödevde istenenler ve yapılanlar](#ödevde-istenenler-ve-yapılanlar)
3. [Ek özellikler](#ek-özellikler)
4. [Hangi dosya ne işe yarıyor?](#hangi-dosya-ne-işe-yarıyor)
5. [Aklında olsun](#aklında-olsun)

---

## Ne arıyorsun?

| Aradığın | Nerede? |
|---|---|
| Projenin tanıtımı ve çalıştırma | [README.md](README.md) |
| Kodun satır satır anlatımı | [ogrenme.md](ogrenme.md#kodun-satır-satır-anlatımı) |
| Ders konuları kodda nerede | [ogrenme.md](ogrenme.md#dersteki-konular-kodda-nerede) |
| Sunumda çıkabilecek sorular | [ogrenme.md](ogrenme.md#sunumda-sorulabilecek-sorular) |
| UML diyagramı | [PDF](UML_Sinif_Diyagrami.pdf), [resim](UML_Diyagrami.png) |
| Kodlar | [src](src) klasörü |

---

## Ödevde istenenler ve yapılanlar

### Programın özellikleri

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

### Teknik şartlar

| İstenen | Nerede yapıldı? |
|---|---|
| Kapsülleme | `private` alanlar |
| Kalıtım | `Kisi`, `Kargo`, `Menu` ve alt sınıfları |
| Çok biçimlilik | `ucretHesapla()`, `bilgileriGoster()` |
| Soyutlama | Üç abstract sınıf, dört arayüz |
| UML sınıf diyagramı | `UML_Sinif_Diyagrami.pdf` |

---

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
| Veri kalıcılığı | Kişiler, kargolar ve hareket geçmişi dosyaya kaydedilir, program yeniden açılınca geri gelir | `VeriDosyasi`, `Serializable` |
| Hatalı giriş kontrolü | Harf yazılınca veya boş bırakılınca program çökmez, tekrar sorar | `Konsol` |

---

## Hangi dosya ne işe yarıyor?

### Kişiler

| Dosya | Ne işe yarıyor? | Anlatımı |
|---|---|---|
| [`Kisi`](src/Kisi.java) | Ortak kişi bilgileri | [Oku](ogrenme.md#1-kisijava) |
| [`Gonderici`](src/Gonderici.java) | Gönderici | [Oku](ogrenme.md#2-gondericijava) |
| [`Alici`](src/Alici.java) | Alıcı | [Oku](ogrenme.md#3-alicijava) |
| [`KargoGorevlisi`](src/KargoGorevlisi.java) | Görevli ve şifre kontrolü | [Oku](ogrenme.md#4-kargogorevlisijava) |

### Kargo

| Dosya | Ne işe yarıyor? | Anlatımı |
|---|---|---|
| [`KargoDurumu`](src/KargoDurumu.java) | Durum isimleri | [Oku](ogrenme.md#5-kargodurumujava) |
| [`KargoHareketi`](src/KargoHareketi.java) | Log kaydı | [Oku](ogrenme.md#6-kargohareketijava) |
| [`KargoBilgisi`](src/KargoBilgisi.java) | Kargoyu sadece görüntüleme (arayüz) | [Oku](ogrenme.md#7-kargobilgisijava) |
| [`Kargo`](src/Kargo.java) | Kargonun bilgileri, takip numarası, durumu | [Oku](ogrenme.md#8-kargojava) |
| [`StandartKargo`](src/StandartKargo.java) | Standart kargo ücreti | [Oku](ogrenme.md#9-standartkargojava) |
| [`HizliKargo`](src/HizliKargo.java) | Hızlı kargo ücreti | [Oku](ogrenme.md#10-hizlikargojava) |

### İşlemler ve kayıtlar

| Dosya | Ne işe yarıyor? | Anlatımı |
|---|---|---|
| [`KargoSorgulama`](src/KargoSorgulama.java) | Takip numarasıyla bulma (arayüz) | [Oku](ogrenme.md#11-kargosorgulamajava) |
| [`KargoIslemleri`](src/KargoIslemleri.java) | Kargo ekleme ve güncelleme (arayüz) | [Oku](ogrenme.md#12-kargoislemlerijava) |
| [`KargoServisi`](src/KargoServisi.java) | Kargoları saklama, arama, güncelleme | [Oku](ogrenme.md#13-kargoservisijava) |
| [`KisiIslemleri`](src/KisiIslemleri.java) | Kişi ekleme ve listeleme (arayüz) | [Oku](ogrenme.md#14-kisiislemlerijava) |
| [`KisiKayitlari`](src/KisiKayitlari.java) | Kişileri saklama | [Oku](ogrenme.md#15-kisikayitlarijava) |
| [`VeriDosyasi`](src/VeriDosyasi.java) | Listeleri dosyaya yazma ve okuma | [Oku](ogrenme.md#16-veridosyasijava) |

### Ekran ve başlangıç

| Dosya | Ne işe yarıyor? | Anlatımı |
|---|---|---|
| [`Konsol`](src/Konsol.java) | Klavyeden okuma | [Oku](ogrenme.md#17-konsoljava) |
| [`Menu`](src/Menu.java) | Menülerin ortak kısmı | [Oku](ogrenme.md#18-menujava) |
| [`MusteriMenu`](src/MusteriMenu.java) | Gönderici ve alıcı menüsü | [Oku](ogrenme.md#19-musterimenujava) |
| [`GorevliMenu`](src/GorevliMenu.java) | Görevli menüsü | [Oku](ogrenme.md#20-gorevlimenujava) |
| [`Main`](src/Main.java) | Programın başlangıcı | [Oku](ogrenme.md#21-mainjava) |

---

## Aklında olsun

- Görevli şifresi: `1234`
- Ağırlık noktayla yazılır: `2.5`
- Kayıtlar programı çalıştırdığın klasördeki `.dat` dosyalarında durur. Silersen program boş başlar.
- Kod değişirse UML ve `ogrenme.md` de güncellenmeli.
