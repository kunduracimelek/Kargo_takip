# Kargo Takip ve Yönetim Sistemi - Kod Rehberi

Nesneye Yönelik Programlama Laboratuvarı dönem projesi. Java ile yazılmış, konsolda çalışan bir kargo takip programı.

Kargo görevlisi kargo oluşturur ve durumunu günceller. Gönderici ve alıcı, takip numarasıyla kargonun nerede olduğuna bakar.

## İçindekiler

1. [Nasıl çalıştırılır?](#nasıl-çalıştırılır)
2. [Program nasıl kullanılır?](#program-nasıl-kullanılır)
3. [Sınıflar ne işe yarıyor?](#sınıflar-ne-işe-yarıyor)
4. [Bir kargo oluşturulunca kodda ne oluyor?](#bir-kargo-oluşturulunca-kodda-ne-oluyor)
5. [Dersteki konular kodda nerede?](#dersteki-konular-kodda-nerede)
6. [Kodda kafa karıştırabilecek yerler](#kodda-kafa-karıştırabilecek-yerler)
7. [Sunumda sorulabilecek sorular](#sunumda-sorulabilecek-sorular)
8. [UML sınıf diyagramı](#uml-sınıf-diyagramı)

## Nasıl çalıştırılır?

Bilgisayarda Java (JDK) kurulu olmalı. Terminalde:

```
cd src
javac -encoding UTF-8 *.java
java Main
```

**VS Code kullanıyorsan:** `src` klasörünü aç, `Main.java` dosyasına gir ve çalıştır. Yazı yazmak için alttaki **TERMINAL** sekmesini kullan. **OUTPUT** sekmesi salt okunurdur, oraya yazılamaz.

## Program nasıl kullanılır?

Açılışta rolünün numarasını yazıyorsun:

| Numara | Rol | Yapabildikleri |
|---|---|---|
| 1 | Kargo görevlisi (şifre: `1234`) | Gönderici ve alıcı ekleme, kargo oluşturma, durum güncelleme, sorgulama |
| 2 | Gönderici | Takip numarasıyla sorgulama, hareket geçmişini görme |
| 3 | Alıcı | Takip numarasıyla sorgulama, hareket geçmişini görme |
| 0 | Çıkış | |

**Denemek için sırayla:**

1. `1` yaz, şifreye `1234` yaz.
2. `1` ile gönderici, `2` ile alıcı ekle. Bunlar olmadan kargo oluşturulamaz.
3. `3` ile kargo oluştur. Program sana `KRG1001` gibi bir takip numarası verir.
4. `4` ile kargonun durumunu değiştir.
5. `0` ile geri dön, `2` (Gönderici) ile gir ve takip numarasını sorgula.

Hareket geçmişi şöyle görünür:

```
--- KRG1001 hareket geçmişi ---
19.12.2026 21:28 | Kabul edildi | Malatya | Görevli: Ahmet Yılmaz
19.12.2026 21:28 | Transfer merkezinde | Ankara | Görevli: Ahmet Yılmaz
19.12.2026 21:28 | Teslim edildi | Ankara | Görevli: Ahmet Yılmaz
```

**Bilmen gereken kurallar:**

- Ağırlığı noktayla yaz: `2,5` değil `2.5`.
- Teslim veya iade edilen kargonun durumu bir daha değiştirilemez.
- Kayıtlar dosyaya yazılmaz, program kapanınca silinir.

**Ücret hesabı:**

| Tür | Hesap | Örnek |
|---|---|---|
| Standart | 50 TL + kilo × 10 TL | 2.5 kg → 75 TL |
| Hızlı | 80 TL + kilo × 15 TL | 2 kg → 110 TL |

## Sınıflar ne işe yarıyor?

Kodu bu sırayla okumak en kolayı.

### Kişiler

| Dosya | Görevi |
|---|---|
| `Kisi` | Herkeste ortak olan ad ve telefonu tutar. Abstract, yani nesnesi oluşturulamaz |
| `Gonderici` | `Kisi`'ye adres ekler |
| `Alici` | `Kisi`'ye teslimat adresi ekler |
| `KargoGorevlisi` | `Kisi`'ye şifre ekler, girilen şifre doğru mu diye bakar |

### Kargo

| Dosya | Görevi |
|---|---|
| `KargoDurumu` | "Dağıtıma çıktı" gibi durumları sabit olarak tutar |
| `KargoHareketi` | Tek bir log kaydı: durum, konum, görevli, tarih |
| `Kargo` | Kargonun bilgileri ve hareket listesi. Abstract |
| `StandartKargo`, `HizliKargo` | Kargo türleri, ücreti farklı hesaplarlar |

### Arayüzler (interface)

Buradaki arayüz pencere veya buton demek değil. Java'da "bu işi yapan sınıfta şu metotlar olmalı" diyen sözleşme demek.

| Dosya | Ne söylüyor? |
|---|---|
| `KargoBilgisi` | Kargonun sadece görüntülenebilen kısmı |
| `KargoSorgulama` | Takip numarasıyla kargo bulma |
| `KargoIslemleri` | Sorgulamaya ek olarak kargo ekleme ve durum güncelleme |
| `KisiIslemleri` | Gönderici ve alıcı ekleme, listeleme |

### Kayıtları tutanlar

| Dosya | Görevi |
|---|---|
| `KargoServisi` | Kargoları listede tutar, arar ve günceller |
| `KisiKayitlari` | Gönderici ve alıcıları listede tutar |

### Ekran

| Dosya | Görevi |
|---|---|
| `Konsol` | Klavyeden okur. Yanlış giriş yapılırsa tekrar sorar |
| `Menu` | Menülerin ortak kısmı. Abstract |
| `GorevliMenu` | Görevlinin menüsü |
| `MusteriMenu` | Gönderici ve alıcının menüsü |
| `Main` | Programı başlatır, role göre menüyü açar |

## Bir kargo oluşturulunca kodda ne oluyor?

1. `GorevliMenu` içindeki `kargoOlustur()` çalışır, gönderici ve alıcıyı listeden seçtirir.
2. İçerik, ağırlık, şube ve tür sorulur.
3. Türe göre `new StandartKargo(...)` veya `new HizliKargo(...)` oluşturulur.
4. `Kargo` yapıcısında `sayac` bir artar ve takip numarası oluşur: `KRG1001`, `KRG1002`...
5. Aynı yapıcı, listeye ilk hareketi ("Kabul edildi") ekler.
6. `kargoEkle()` ile kargo, `KargoServisi` içindeki listeye girer.

**Durum güncellenince:** `GorevliMenu` → `KargoServisi` kargoyu bulur → `Kargo` listeye yeni bir `KargoHareketi` ekler. Güncel durum ayrı bir yerde tutulmaz, **listedeki son hareketin durumudur**.

## Dersteki konular kodda nerede?

### Kapsülleme

Alanlar `private`, dışarıdan sadece metotlarla ulaşılır. Örneğin `KargoGorevlisi` içinde `getSifre()` yok. Şifre dışarı verilmez, sadece doğru mu diye sorulabilir:

```java
public boolean sifreDogruMu(String girilenSifre) {
    return sifre.equals(girilenSifre);
}
```

### Kalıtım

`Gonderici`, `Alici` ve `KargoGorevlisi`, `Kisi` sınıfından türer. Ad ve telefonu üç kere yazmak yerine bir kere yazdık. `super(...)` üst sınıfın yapıcısını çağırır:

```java
public Gonderici(String adSoyad, String telefon, String adres) {
    super(adSoyad, telefon);
    this.adres = adres;
}
```

### Soyutlama

`Kisi`, `Kargo` ve `Menu` abstract sınıflardır. Abstract metodun gövdesi yoktur, alt sınıf yazmak zorundadır:

```java
public abstract double ucretHesapla();
```

Dört arayüz de soyutlamanın parçası.

### Çok biçimlilik

Aynı metot, nesnenin gerçek türüne göre farklı çalışır. `kargo.ucretHesapla()` yazınca nesne `HizliKargo` ise onun hesabı, `StandartKargo` ise onunki çalışır.

- **Overriding:** alt sınıfın üst sınıftaki metodu yeniden yazması. Örnek: `bilgileriGoster()`
- **Overloading:** aynı isim, farklı parametre. Örnek: `Konsol` içindeki iki `sayiOku()`

### Diğerleri

| Konu | Yeri |
|---|---|
| `static` | `Kargo` içindeki `sayac`, bütün kargolar aynı sayacı paylaşır |
| `static final` sabit | `KargoDurumu`, kargo ücretleri |
| Upcasting | `Kargo kargo = new HizliKargo(...)` |
| Downcasting, `instanceof` | `GorevliMenu` içindeki `kargoOlustur()` sonu |
| Aggregation | `Kargo` ile `Gonderici`: gönderici kargo olmadan da vardır |
| Composition | `Kargo` ile `KargoHareketi`: hareket tek başına anlamsızdır |

## Kodda kafa karıştırabilecek yerler

**`scanner.nextLine()` neden fazladan yazılmış?**
`nextInt()` sayıyı okur ama Enter'ı bırakır. Temizlemezsek sonraki yazı sorusu boş geçilir.

**`hasNextInt()` ne yapıyor?**
Yazılan şey tam sayı mı diye bakar. Böylece harf yazılınca program çökmez, tekrar sorar.

**`Locale.US` ne işe yarıyor?**
Ondalıklı sayılar her bilgisayarda noktayla yazılsın diye var.

**Neden `==` değil `equals`?**
`String` bir nesnedir. `==` aynı nesne mi diye bakar, `equals` içindeki yazıyı karşılaştırır. `equalsIgnoreCase` ayrıca büyük küçük harfi önemsemez, `krg1001` yazsan da bulur.

**`sira - 1` neden var?**
Ekrandaki liste 1'den, `ArrayList` ise 0'dan başlar.

**`kargoBul()` neden `null` dönebiliyor?**
Kargo bulunamadı demek. Kullanmadan önce `if (kargo != null)` diye bakıyoruz, yoksa program hata verir.

## Sunumda sorulabilecek sorular

Önce cevabı kendin söyle, sonra aç.

<details>
<summary>Takip numarası nasıl benzersiz oluyor?</summary>

`sayac` static olduğu için bütün kargolar aynı sayacı paylaşır. Her yeni kargoda bir artar, aynı numara iki kere çıkmaz.
</details>

<details>
<summary>Gönderici neden kargonun durumunu değiştiremiyor?</summary>

`MusteriMenu`'ye `KargoIslemleri` değil `KargoSorgulama` veriliyor. O arayüzde sadece `kargoBul()` var. Dönen `KargoBilgisi` içinde de güncelleme metodu yok.
</details>

<details>
<summary>Kisi neden arayüz değil de abstract sınıf?</summary>

Ad ve telefon gibi ortak alanları ve yazılmış metotları var. Arayüzde nesneye ait alan tutulamaz.
</details>

<details>
<summary>Kisi'nin nesnesi oluşturulamıyorsa neden yapıcısı var?</summary>

Alt sınıflar ortak alanları doldurmak için `super(...)` ile onu çağırıyor.
</details>

<details>
<summary>Kargo neden Gonderici'den türemiyor?</summary>

Kalıtım "bir ...dır" ilişkisidir. Kargo bir gönderici değildir, kargonun bir göndericisi vardır (has-a).
</details>

<details>
<summary>Neden setDurum() metodu yok?</summary>

Durum doğrudan değiştirilseydi log kaydı unutulabilirdi. `durumGuncelle()` her değişiklikte listeye yeni bir hareket ekliyor.
</details>

<details>
<summary>instanceof kontrolü olmasa ne olurdu?</summary>

Standart kargoyu `HizliKargo`'ya çevirmeye çalışınca `ClassCastException` hatası alırdık.
</details>

<details>
<summary>Arayüz kullanmanın faydası ne?</summary>

Menü, kargoların listede tutulduğunu bilmez. Yarın dosyada tutan başka bir sınıf yazılsa menü değişmez. Buna zayıf coupling denir.
</details>

## UML sınıf diyagramı

![UML sınıf diyagramı](UML_Sinif_Diyagrami.png)

Daha net görmek için [PDF halini](UML_Sinif_Diyagrami.pdf) açabilirsin. Okların anlamı diyagramın sol altında yazıyor.

> Koda yeni sınıf veya metot eklersen diyagramın da güncellenmesi gerekir.
