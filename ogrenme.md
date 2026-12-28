# Kod Anlatımı

Projedeki 21 `.java` dosyasının satır satır anlatımı, ders konuları ve sunum soruları.

> Projenin kısa özeti için [rehber.md](rehber.md) dosyasına bak.

## İçindekiler

1. [Bir kargo oluşturulunca kodda ne oluyor?](#bir-kargo-oluşturulunca-kodda-ne-oluyor)
2. [Kodun satır satır anlatımı](#kodun-satır-satır-anlatımı)
3. [Ücret hesaplama nasıl çalışıyor?](#ücret-hesaplama-nasıl-çalışıyor)
4. [Dersteki konular kodda nerede?](#dersteki-konular-kodda-nerede)
5. [Kodda kafa karıştırabilecek yerler](#kodda-kafa-karıştırabilecek-yerler)
6. [UML çizgileri ne demek?](#uml-çizgileri-ne-demek)
7. [Sunumda sorulabilecek sorular](#sunumda-sorulabilecek-sorular)

## Dosya listesi

Bir dosyanın adına tıklayınca anlatımına gider.

| Grup | Dosyalar |
|---|---|
| Kişiler | [Kisi](#1-kisijava), [Gonderici](#2-gondericijava), [Alici](#3-alicijava), [KargoGorevlisi](#4-kargogorevlisijava) |
| Kargo | [KargoDurumu](#5-kargodurumujava), [KargoHareketi](#6-kargohareketijava), [KargoBilgisi](#7-kargobilgisijava), [Kargo](#8-kargojava), [StandartKargo](#9-standartkargojava), [HizliKargo](#10-hizlikargojava) |
| İşlemler ve kayıtlar | [KargoSorgulama](#11-kargosorgulamajava), [KargoIslemleri](#12-kargoislemlerijava), [KargoServisi](#13-kargoservisijava), [KisiIslemleri](#14-kisiislemlerijava), [KisiKayitlari](#15-kisikayitlarijava), [VeriDosyasi](#16-veridosyasijava) |
| Ekran ve başlangıç | [Konsol](#17-konsoljava), [Menu](#18-menujava), [MusteriMenu](#19-musterimenujava), [GorevliMenu](#20-gorevlimenujava), [Main](#21-mainjava) |

---

## Bir kargo oluşturulunca kodda ne oluyor?

1. `GorevliMenu` içindeki `kargoOlustur()` çalışır, gönderici ve alıcıyı listeden seçtirir.
2. İçerik, ağırlık, şube ve tür sorulur.
3. Türe göre `new StandartKargo(...)` veya `new HizliKargo(...)` oluşturulur.
4. `Kargo` yapıcısında `sayac` bir artar ve takip numarası oluşur: `KRG1001`, `KRG1002`...
5. Aynı yapıcı, listeye ilk hareketi ("Kabul edildi") ekler.
6. `kargoEkle()` ile kargo, `KargoServisi` içindeki listeye girer ve liste `kargolar.dat` dosyasına yazılır.

**Durum güncellenince:** `GorevliMenu` → `KargoServisi` kargoyu bulur → `Kargo` listeye yeni bir `KargoHareketi` ekler. Güncel durum ayrı bir yerde tutulmaz, **listedeki son hareketin durumudur**. Ardından liste yine dosyaya yazılır.

**Program açılırken:** `KisiKayitlari` ve `KargoServisi` yapıcıları listeleri dosyadan okur, dosya yoksa boş listeyle başlar.

---

## Kodun satır satır anlatımı

Dosyalar kolaydan zora sıralı. Her kod parçasının altında ne yaptığı yazıyor. Kısa bir sözlük:

| Yazım | Anlamı |
|---|---|
| `public` | Her yerden erişilir |
| `private` | Sadece aynı sınıfın içinden erişilir |
| `protected` | Aynı paketten ve alt sınıflardan erişilir |
| `void` | Metot değer döndürmez |
| `return` | Metottan çıkar, varsa değeri geri verir |
| `this.x` | Bu nesnenin `x` alanı |
| `super(...)` | Üst sınıfın yapıcısını çağırır |
| `@Override` | "Üst sınıftaki veya arayüzdeki metodu yazıyorum" demek. Adı yanlış yazarsak derleyici uyarır |

---

### 1. Kisi.java

Gönderici, alıcı ve görevlinin ortak özelliklerini tutar.

#### Sınıf tanımı

```java
import java.io.Serializable;

public abstract class Kisi implements Serializable {
```

`implements Serializable`: bu sınıfın nesneleri dosyaya yazılabilir. `Serializable` Java'nın hazır arayüzüdür, içinde yazmamız gereken metot yoktur. `Gonderici` ve `Alici` kalıtımla bu özelliği de alır.

`abstract` olduğu için `new Kisi(...)` yazılamaz. Sistemde sadece "kişi" olan biri yok; herkes ya gönderici, ya alıcı, ya görevli.

#### Alanlar

```java
private String adSoyad;
private String telefon;
```

Herkeste olan iki bilgi. `private` olduğu için alt sınıflar bile bunlara doğrudan erişemez.

#### Yapıcı

```java
public Kisi(String adSoyad, String telefon) {
    this.adSoyad = adSoyad;
    this.telefon = telefon;
}
```

Yapıcı (constructor). Adı sınıfla aynıdır, dönüş tipi yoktur. `this.adSoyad` nesnenin alanı, sağdaki `adSoyad` dışarıdan gelen değerdir. `Kisi` nesnesi oluşmasa da alt sınıflar bunu `super(...)` ile çağırır.

#### `getRol()`

```java
public abstract String getRol();
```

Gövdesi yok. Her alt sınıf kendi rolünü yazmak zorunda, yazmazsa derlenmez.

#### `getAdSoyad()`

```java
public String getAdSoyad() {
    return adSoyad;
}
```

Getter. Private alanı dışarıya okutur. Setter olmadığı için isim sonradan değiştirilemez.

#### `bilgileriGoster()`

```java
public void bilgileriGoster() {
    System.out.println(getRol() + ": " + adSoyad + " - Telefon: " + telefon);
}
```

Örneğin `Gönderici: Ayşe Kaya - Telefon: 0555` yazar. `getRol()` hangi nesnedeysek onun metodunu çalıştırır (çok biçimlilik).

[↑ Dosya listesine dön](#dosya-listesi)

---

### 2. Gonderici.java

#### Sınıf tanımı

```java
public class Gonderici extends Kisi {
```

`extends Kisi`: gönderici bir kişidir. Ad, telefon ve `getAdSoyad()` hazır gelir.

#### Alan

```java
private String adres;
```

Sadece göndericiye ait ek bilgi.

#### Yapıcı

```java
public Gonderici(String adSoyad, String telefon, String adres) {
    super(adSoyad, telefon);
    this.adres = adres;
}
```

Üç bilgi alır. Ad ve telefonu `super(...)` ile `Kisi`'nin yapıcısına gönderir, çünkü o alanlar orada `private`. Adresi kendisi tutar. `super(...)` ilk satırda olmalıdır.

#### `getRol()`

```java
@Override
public String getRol() {
    return "Gönderici";
}
```

`Kisi`'deki abstract metodu yazıyor.

#### `bilgileriGoster()`

```java
@Override
public void bilgileriGoster() {
    super.bilgileriGoster();
    System.out.println("  Adres: " + adres);
}
```

Overriding. `super.bilgileriGoster()` önce `Kisi`'nin satırını yazdırır, sonra adresi ekleriz. Böylece aynı kodu tekrar yazmadık.

[↑ Dosya listesine dön](#dosya-listesi)

---

### 3. Alici.java

`Gonderici` ile aynı mantık, adres yerine teslimat adresi var.

#### Sınıf tanımı ve alanlar

```java
public class Alici extends Kisi {

    private String teslimatAdresi;
```

#### Yapıcı

```java
public Alici(String adSoyad, String telefon, String teslimatAdresi) {
    super(adSoyad, telefon);
    this.teslimatAdresi = teslimatAdresi;
}
```

#### `getRol()`

```java
@Override
public String getRol() {
    return "Alıcı";
}
```

#### `bilgileriGoster()`

```java
@Override
public void bilgileriGoster() {
    super.bilgileriGoster();
    System.out.println("  Teslimat adresi: " + teslimatAdresi);
}
```

**Neden ayrı sınıf?** Rolleri farklı. Ayrıca kargo oluştururken yanlışlıkla alıcı yerine gönderici verirsek derleyici hata verir.

[↑ Dosya listesine dön](#dosya-listesi)

---

### 4. KargoGorevlisi.java

#### Sınıf tanımı ve alanlar

```java
public class KargoGorevlisi extends Kisi {

    private String sifre;
```

#### Yapıcı

```java
public KargoGorevlisi(String adSoyad, String telefon, String sifre) {
    super(adSoyad, telefon);
    this.sifre = sifre;
}
```

#### `getRol()`

```java
@Override
public String getRol() {
    return "Kargo Görevlisi";
}
```

Buraya kadar diğerleriyle aynı, ek bilgi şifre.

#### `sifreDogruMu()`

```java
public boolean sifreDogruMu(String girilenSifre) {
    return sifre.equals(girilenSifre);
}
```

Girilen şifre doğruysa `true`, değilse `false` döner. `getSifre()` yazmadık, çünkü şifrenin kendisini kimsenin görmesi gerekmiyor. Yazılar `==` ile değil `equals` ile karşılaştırılır.

[↑ Dosya listesine dön](#dosya-listesi)

---

### 5. KargoDurumu.java

#### Sınıf ve sabitler

```java
public class KargoDurumu {

    public static final String KABUL_EDILDI = "Kabul edildi";
    public static final String TRANSFER_MERKEZINDE = "Transfer merkezinde";
    public static final String DAGITIMDA = "Dağıtıma çıktı";
    public static final String TESLIM_EDILDI = "Teslim edildi";
    public static final String IADE_EDILDI = "İade edildi";
}
```

Kargonun alabileceği beş durum.

- `static`: nesne oluşturmadan `KargoDurumu.DAGITIMDA` diye kullanılır.
- `final`: sonradan değiştirilemez. Sabitler büyük harfle yazılır.
- Her yerde elle `"Dağıtıma çıktı"` yazsaydık bir harf hatası karşılaştırmayı bozardı.

[↑ Dosya listesine dön](#dosya-listesi)

---

### 6. KargoHareketi.java

Tek bir log kaydı. Durum her değiştiğinde bundan yeni bir nesne oluşur.

#### İçe aktarma

```java
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
```

Tarih için Java'nın hazır sınıfları ve dosyaya kaydetmek için `Serializable`.

#### Sınıf tanımı ve alanlar

```java
public class KargoHareketi implements Serializable {

    private String durum;
    private String konum;
    private String gorevliAdi;
    private String tarih;
```

Hangi durum, nerede, kim yaptı, ne zaman.

#### Yapıcı

```java
public KargoHareketi(String durum, String konum, String gorevliAdi) {
    this.durum = durum;
    this.konum = konum;
    this.gorevliAdi = gorevliAdi;
    this.tarih = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm"));
}
```

İlk üç bilgi dışarıdan gelir. Tarih dışarıdan alınmaz: `LocalDateTime.now()` o anı verir, `format(...)` onu `19.12.2026 21:28` gibi yazıya çevirir. `MM` ay, `mm` dakikadır.

#### `getDurum()`

```java
public String getDurum() {
    return durum;
}
```

`Kargo`, güncel durumu öğrenmek için bunu kullanır.

#### `bilgileriGoster()`

```java
public void bilgileriGoster() {
    System.out.println(tarih + " | " + durum + " | " + konum + " | Görevli: " + gorevliAdi);
}
```

Kaydı tek satırda yazar.

[↑ Dosya listesine dön](#dosya-listesi)

---

### 7. KargoBilgisi.java

#### Arayüz tanımı

```java
public interface KargoBilgisi {

    String getTakipNo();

    String getDurum();

    boolean islemiBittiMi();

    void bilgileriGoster();

    void hareketleriGoster();
}
```

Arayüz: metotların sadece adı var, gövdesi yok. Gövdeleri `Kargo` sınıfı yazıyor. Arayüzdeki metotlar kendiliğinden `public abstract` olur.

Menüler kargoyu bu arayüzle görür. İçinde `durumGuncelle()` olmadığı için müşteri menüsü kargoyu değiştiremez.

[↑ Dosya listesine dön](#dosya-listesi)

---

### 8. Kargo.java

Projenin en önemli sınıfı.

#### İçe aktarma

```java
import java.io.Serializable;
import java.util.ArrayList;
```

`ArrayList`, boyutu kendiliğinden büyüyen listedir.

#### Sınıf tanımı

```java
public abstract class Kargo implements KargoBilgisi, Serializable {
```

`abstract`: her kargo ya standart ya hızlıdır. `implements KargoBilgisi`: o arayüzdeki metotları yazacağına söz veriyor. `Serializable`: kargolar dosyaya kaydedilebiliyor. İçindeki gönderici, alıcı ve hareket listesi de onunla birlikte yazılır.

#### Alan

```java
private static int sayac = 1000;
```

`static` olduğu için her kargonun ayrı sayacı yok, hepsi tek sayacı paylaşır.

#### Alanlar

```java
private String takipNo;
private Gonderici gonderici;
private Alici alici;
private String icerik;
private double agirlik;
private ArrayList<KargoHareketi> hareketler;
```

Kargonun bilgileri. `gonderici` ve `alici` birer nesnedir: kargonun bir göndericisi **vardır** (has-a). `hareketler`, log kayıtlarının listesi.

#### Yapıcı

```java
public Kargo(Gonderici gonderici, Alici alici, String icerik, double agirlik,
             String sube, String gorevliAdi) {
    sayac++;
    this.takipNo = "KRG" + sayac;
    this.gonderici = gonderici;
    this.alici = alici;
    this.icerik = icerik;
    this.agirlik = agirlik;
    this.hareketler = new ArrayList<>();
    hareketler.add(new KargoHareketi(KargoDurumu.KABUL_EDILDI, sube, gorevliAdi));
}
```

Sırayla:

1. `sayac++` sayacı bir artırır: 1001.
2. `"KRG" + sayac` takip numarasını oluşturur: `KRG1001`.
3. Gelen bilgiler alanlara yazılır.
4. `new ArrayList<>()` boş listeyi oluşturur.
5. İlk hareket ("Kabul edildi") eklenir. Böylece durumu olmayan kargo olmaz.

#### `sayaciAyarla()`

```java
public static void sayaciAyarla(int kargoSayisi) {
    sayac = 1000 + kargoSayisi;
}
```

`static` alanlar nesneye ait olmadığı için dosyaya kaydedilmez. Program yeniden açılınca `sayac` 1000'den başlar. Kayıtlar yüklendikten sonra bu metotla sayaç ilerletilir: dosyada 2 kargo varsa sayaç 1002 olur, sıradaki kargo `KRG1003` alır. Programda kargo silinmediği için kargo sayısına bakmak yeterli.

#### Abstract metotlar

```java
public abstract String getTur();

public abstract double ucretHesapla();
```

Türü ve ücreti alt sınıflar belirler.

#### `getTakipNo()`

```java
@Override
public String getTakipNo() {
    return takipNo;
}
```

#### `getAgirlik()`

```java
public double getAgirlik() {
    return agirlik;
}
```

Getter'lar. `getAgirlik()` alt sınıflara ücret hesabı için lazım.

#### `getDurum()`

```java
@Override
public String getDurum() {
    KargoHareketi sonHareket = hareketler.get(hareketler.size() - 1);
    return sonHareket.getDurum();
}
```

Son hareketi alıp durumunu döndürür. Liste 0'dan başladığı için son elemanın sırası `size() - 1`'dir. 3 hareket varsa sıraları 0, 1, 2'dir.

#### `islemiBittiMi()`

```java
@Override
public boolean islemiBittiMi() {
    return getDurum().equals(KargoDurumu.TESLIM_EDILDI)
            || getDurum().equals(KargoDurumu.IADE_EDILDI);
}
```

`||` "veya" demek. Teslim veya iade edilmişse `true` döner.

#### `durumGuncelle()`

```java
public boolean durumGuncelle(String yeniDurum, String konum, String gorevliAdi) {
    if (islemiBittiMi()) {
        return false;
    }
    hareketler.add(new KargoHareketi(yeniDurum, konum, gorevliAdi));
    return true;
}
```

İşlemi bitmişse hiçbir şey yapmadan `false` döner. Bitmemişse listeye yeni hareket ekler ve `true` döner. Durumu değiştirmenin tek yolu bu, o yüzden log kaydı unutulmaz.

#### `bilgileriGoster()`

```java
@Override
public void bilgileriGoster() {
    System.out.println("Takip no: " + takipNo);
    gonderici.bilgileriGoster();
    alici.bilgileriGoster();
    System.out.println("Tür: " + getTur());
    System.out.println("İçerik: " + icerik);
    System.out.println("Ağırlık: " + agirlik + " kg");
    System.out.println("Ücret: " + ucretHesapla() + " TL");
    System.out.println("Güncel durum: " + getDurum());
}
```

Bütün bilgileri yazar. Gönderici ve alıcı kendi bilgilerini kendileri yazdırır. `getTur()` ve `ucretHesapla()` kargonun gerçek türüne göre çalışır.

#### `hareketleriGoster()`

```java
@Override
public void hareketleriGoster() {
    System.out.println("--- " + takipNo + " hareket geçmişi ---");
    for (KargoHareketi hareket : hareketler) {
        hareket.bilgileriGoster();
    }
}
```

`for (KargoHareketi hareket : hareketler)`: "listedeki her hareket için" demek. Hepsini sırayla yazdırır.

[↑ Dosya listesine dön](#dosya-listesi)

---

### 9. StandartKargo.java

#### Sınıf tanımı ve alanlar

```java
public class StandartKargo extends Kargo {

    private static final double ACILIS_UCRETI = 50;
    private static final double KG_UCRETI = 10;
```

Ücret sabitleri. Fiyat değişirse sadece burası düzeltilir.

#### Yapıcı

```java
public StandartKargo(Gonderici gonderici, Alici alici, String icerik, double agirlik,
                     String sube, String gorevliAdi) {
    super(gonderici, alici, icerik, agirlik, sube, gorevliAdi);
}
```

Kendine ait ek alanı yok, hepsini `Kargo`'nun yapıcısına gönderir.

#### `getTur()`

```java
@Override
public String getTur() {
    return "Standart kargo";
}
```

#### `ucretHesapla()`

```java
@Override
public double ucretHesapla() {
    return ACILIS_UCRETI + getAgirlik() * KG_UCRETI;
}
```

2.5 kg için: 50 + 2.5 × 10 = **75 TL**. `agirlik` üst sınıfta private olduğu için `getAgirlik()` ile alıyoruz.

[↑ Dosya listesine dön](#dosya-listesi)

---

### 10. HizliKargo.java

Aynı yapı, ücretler farklı.

#### Sınıf tanımı ve alanlar

```java
public class HizliKargo extends Kargo {

    private static final double ACILIS_UCRETI = 80;
    private static final double KG_UCRETI = 15;
```

#### Yapıcı

```java
public HizliKargo(Gonderici gonderici, Alici alici, String icerik, double agirlik,
                  String sube, String gorevliAdi) {
    super(gonderici, alici, icerik, agirlik, sube, gorevliAdi);
}
```

#### `getTur()`

```java
@Override
public String getTur() {
    return "Hızlı kargo";
}
```

#### `ucretHesapla()`

```java
@Override
public double ucretHesapla() {
    return ACILIS_UCRETI + getAgirlik() * KG_UCRETI;
}
```

2 kg için: 80 + 2 × 15 = **110 TL**.

#### `oncelikNotuGoster()`

```java
public void oncelikNotuGoster() {
    System.out.println("Not: Hızlı kargo, öncelikli olarak yola çıkarılmalı.");
}
```

Sadece hızlı kargoda olan metot. `Kargo` türündeki değişkenden çağrılamaz, bu yüzden `GorevliMenu`'de downcasting yapıyoruz.

[↑ Dosya listesine dön](#dosya-listesi)

---

### 11. KargoSorgulama.java

#### Arayüz tanımı

```java
public interface KargoSorgulama {

    KargoBilgisi kargoBul(String takipNo);
}
```

Gönderici ve alıcının yapabildiği tek işlem. Geriye `Kargo` değil `KargoBilgisi` döner, yani sadece görüntülenebilir hali.

[↑ Dosya listesine dön](#dosya-listesi)

---

### 12. KargoIslemleri.java

#### Arayüz tanımı

```java
public interface KargoIslemleri extends KargoSorgulama {

    void kargoEkle(Kargo kargo);

    boolean durumGuncelle(String takipNo, String yeniDurum, String konum, String gorevliAdi);
}
```

Görevlinin işlemleri. `extends KargoSorgulama` dediğimiz için `kargoBul()` da buna dahil. Sınıf arayüzü `implements` eder, arayüz arayüzü `extends` eder.

[↑ Dosya listesine dön](#dosya-listesi)

---

### 13. KargoServisi.java

#### İçe aktarma

```java
import java.util.ArrayList;
```

#### Sınıf tanımı ve alanlar

```java
public class KargoServisi implements KargoIslemleri {

    private ArrayList<Kargo> kargolar;
```

Kargoların durduğu liste. `StandartKargo` ve `HizliKargo` aynı listede durabilir, çünkü ikisi de `Kargo`.

#### Yapıcı

```java
@SuppressWarnings("unchecked")
public KargoServisi() {
    kargolar = (ArrayList<Kargo>) VeriDosyasi.oku("kargolar.dat", new ArrayList<Kargo>());
    Kargo.sayaciAyarla(kargolar.size());
}
```

Önceki çalıştırmadan kalan kargoları yükler, sonra takip numarası sayacını ilerletir. `oku()` geriye `Object` verdiği için `(ArrayList<Kargo>)` ile türünü çeviriyoruz. Derleyici bu çevirmeyi denetleyemediği için uyarır, `@SuppressWarnings("unchecked")` o uyarıyı kapatır.

#### `kargoEkle()`

```java
@Override
public void kargoEkle(Kargo kargo) {
    kargolar.add(kargo);
    kaydet();
}
```

Listeye ekler ve dosyaya kaydeder.

#### `kargoBul()`

```java
@Override
public KargoBilgisi kargoBul(String takipNo) {
    return listedeAra(takipNo);
}
```

Aramayı aşağıdaki `listedeAra()` yapar, sonuç `KargoBilgisi` olarak döner.

#### `durumGuncelle()`

```java
@Override
public boolean durumGuncelle(String takipNo, String yeniDurum, String konum, String gorevliAdi) {
    Kargo kargo = listedeAra(takipNo);
    if (kargo == null) {
        return false;
    }
    boolean basarili = kargo.durumGuncelle(yeniDurum, konum, gorevliAdi);
    if (basarili) {
        kaydet();
    }
    return basarili;
}
```

Önce kargoyu bulur. Yoksa `false` döner. Varsa işi kargonun kendisine bırakır, durum değiştiyse listeyi kaydeder.

#### `kaydet()`

```java
private void kaydet() {
    VeriDosyasi.yaz("kargolar.dat", kargolar);
}
```

Kargo listesini hareket geçmişleriyle birlikte dosyaya yazar. Kayıt çıkışta değil her değişiklikte yapılır, program aniden kapatılsa da veri dosyada kalır.

#### `listedeAra()`

```java
private Kargo listedeAra(String takipNo) {
    for (Kargo kargo : kargolar) {
        if (kargo.getTakipNo().equalsIgnoreCase(takipNo)) {
            return kargo;
        }
    }
    return null;
}
```

Listeyi baştan sona gezer, takip numarası eşleşeni döndürür. Döngü biter de bulamazsa `null` (hiçbir şey) döner. `equalsIgnoreCase` sayesinde `krg1001` de bulunur. `private`, çünkü sadece bu sınıfın işi.

[↑ Dosya listesine dön](#dosya-listesi)

---

### 14. KisiIslemleri.java

#### Arayüz tanımı

```java
public interface KisiIslemleri {

    void gondericiEkle(Gonderici gonderici);

    void aliciEkle(Alici alici);

    int gondericiSayisi();

    int aliciSayisi();

    void gondericileriListele();

    void alicilariListele();

    Gonderici gondericiGetir(int sira);

    Alici aliciGetir(int sira);
}
```

Kişi kayıtlarıyla yapılabilecek işlemler: ekleme, sayma, listeleme, sıra numarasıyla seçme.

[↑ Dosya listesine dön](#dosya-listesi)

---

### 15. KisiKayitlari.java

#### İçe aktarma

```java
import java.util.ArrayList;
```

#### Sınıf tanımı ve alanlar

```java
public class KisiKayitlari implements KisiIslemleri {

    private ArrayList<Gonderici> gondericiler;
    private ArrayList<Alici> alicilar;
```

İki ayrı liste: göndericiler ve alıcılar.

#### Yapıcı

```java
@SuppressWarnings("unchecked")
public KisiKayitlari() {
    gondericiler = (ArrayList<Gonderici>) VeriDosyasi.oku("gondericiler.dat",
            new ArrayList<Gonderici>());
    alicilar = (ArrayList<Alici>) VeriDosyasi.oku("alicilar.dat", new ArrayList<Alici>());
}
```

İki listeyi de dosyadan yükler. Dosya yoksa boş liste gelir.

#### `gondericiEkle()`

```java
@Override
public void gondericiEkle(Gonderici gonderici) {
    gondericiler.add(gonderici);
    VeriDosyasi.yaz("gondericiler.dat", gondericiler);
}
```

#### `aliciEkle()`

```java
@Override
public void aliciEkle(Alici alici) {
    alicilar.add(alici);
    VeriDosyasi.yaz("alicilar.dat", alicilar);
}
```

Listeye ekler ve dosyaya kaydeder.

#### `gondericiSayisi()`

```java
@Override
public int gondericiSayisi() {
    return gondericiler.size();
}
```

#### `aliciSayisi()`

```java
@Override
public int aliciSayisi() {
    return alicilar.size();
}
```

`size()` listedeki eleman sayısıdır.

#### `gondericileriListele()`

```java
@Override
public void gondericileriListele() {
    for (int i = 0; i < gondericiler.size(); i++) {
        System.out.println((i + 1) + ") " + gondericiler.get(i).getAdSoyad());
    }
}
```

#### `alicilariListele()`

```java
@Override
public void alicilariListele() {
    for (int i = 0; i < alicilar.size(); i++) {
        System.out.println((i + 1) + ") " + alicilar.get(i).getAdSoyad());
    }
}
```

`1) Ayşe Kaya` şeklinde yazar. `i` 0'dan başladığı için ekrana `i + 1` yazıyoruz. Parantez, önce toplama yapıldığı açıkça görülsün diye.

#### `gondericiGetir()`

```java
@Override
public Gonderici gondericiGetir(int sira) {
    return gondericiler.get(sira - 1);
}
```

#### `aliciGetir()`

```java
@Override
public Alici aliciGetir(int sira) {
    return alicilar.get(sira - 1);
}
```

Yukarıdakinin tersi: ekrandaki 1 numara, listede 0. sıradadır.

[↑ Dosya listesine dön](#dosya-listesi)

---

### 16. VeriDosyasi.java

Listeleri dosyaya yazan ve dosyadan okuyan küçük sınıf. Nesneyi olduğu gibi dosyaya yazmaya **serileştirme** denir.

#### İçe aktarma

```java
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
```

Dosya işlemleri için Java'nın hazır sınıfları.

#### `oku()`

```java
// Dosya henüz yoksa verilen boş listeyi döndürür.
public static Object oku(String dosyaAdi, Object bosListe) {
    File dosya = new File(dosyaAdi);
    if (!dosya.exists()) {
        return bosListe;
    }
    try (ObjectInputStream giris = new ObjectInputStream(new FileInputStream(dosya))) {
        return giris.readObject();
    } catch (Exception e) {
        // Boş listeyle devam etseydik ilk kayıtta eski verilerin üzerine yazılırdı.
        System.out.println("HATA: " + dosya.getAbsolutePath() + " dosyası okunamadı.");
        System.out.println("Kayıtlar kaybolmasın diye program durduruldu.");
        System.out.println("Dosyayı başka bir klasöre taşıyıp programı yeniden başlatın.");
        System.exit(1);
        return null; // buraya gelinmez, derleyici istiyor
    }
}
```

- Dosya yoksa program ilk kez çalışıyordur, boş liste döner.
- `ObjectInputStream.readObject()` dosyadaki listeyi nesneleriyle birlikte geri kurar.
- `try (...)` parantezindeki dosya, iş bitince kendiliğinden kapanır.
- Dosya var ama bozuksa mesaj yazıp `System.exit(1)` ile programı durdurur. Boş listeyle devam etseydi ilk kayıtta eski verilerin üzerine yazardı.

#### `yaz()`

```java
public static void yaz(String dosyaAdi, Object liste) {
    // Önce geçici dosyaya yazılır. Yazma yarıda kalırsa asıl dosya bozulmaz.
    File gecici = new File(dosyaAdi + ".tmp");
    try {
        try (ObjectOutputStream cikis = new ObjectOutputStream(new FileOutputStream(gecici))) {
            cikis.writeObject(liste);
        }
        Files.move(gecici.toPath(), new File(dosyaAdi).toPath(),
                StandardCopyOption.REPLACE_EXISTING);
    } catch (IOException e) {
        System.out.println("UYARI: " + dosyaAdi + " dosyasına yazılamadı. "
                + "Son değişiklik program kapanınca kaybolabilir.");
    }
}
```

- `ObjectOutputStream.writeObject()` listeyi içindeki bütün nesnelerle yazar.
- Önce `.tmp` uzantılı geçici dosyaya yazılır, sonra `Files.move` ile asıl dosyanın yerine konur. Yazma yarıda kalırsa eski dosya sağlam kalır.
- Yazılamazsa program çökmez, kullanıcıyı uyarır.

`KargoGorevlisi` hiçbir dosyaya yazılmaz, şifre yalnızca `Main` içinde durur.

[↑ Dosya listesine dön](#dosya-listesi)

---

### 17. Konsol.java

Klavyeden okuma işleri.

#### İçe aktarma

```java
import java.util.Locale;
import java.util.Scanner;
```

#### Sınıf tanımı ve alanlar

```java
public class Konsol {

    private Scanner scanner = new Scanner(System.in);
```

`System.in` klavye demek. `Scanner` klavyeden yazılanı okur.

#### Yapıcı

```java
public Konsol() {
    scanner.useLocale(Locale.US);
}
```

`Scanner` sayıları her bilgisayarda aynı biçimde okusun diye.

#### `metinOku()`

```java
public String metinOku(String mesaj) {
    System.out.print(mesaj);
    String metin = scanner.nextLine().trim();
    while (metin.isEmpty()) {
        System.out.print("Boş bırakılamaz, tekrar yazın: ");
        metin = scanner.nextLine().trim();
    }
    System.out.println();
    return metin;
}
```

Mesajı yazar, satırı okur. `trim()` baştaki ve sondaki boşlukları siler. Boş bırakılırsa dolu bir şey yazılana kadar tekrar sorar. Sondaki boş `println()` ekranda bir satır boşluk bırakır.

#### `sayiOku(mesaj)`

```java
public int sayiOku(String mesaj) {
    System.out.print(mesaj);
    while (!scanner.hasNextInt()) {
        scanner.nextLine();
        System.out.print("Lütfen sayı yazın: ");
    }
    int sayi = scanner.nextInt();
    scanner.nextLine();
    System.out.println();
    return sayi;
}
```

- `hasNextInt()`: yazılan şey tam sayı mı? `!` "değil" demek.
- Sayı değilse `nextLine()` yanlış yazılanı atar, tekrar sorar.
- `nextInt()` sayıyı okur ama Enter'ı bırakır, ondan sonraki `nextLine()` Enter'ı temizler.

#### `sayiOku(mesaj, enAz, enCok)`

```java
public int sayiOku(String mesaj, int enAz, int enCok) {
    int sayi = sayiOku(mesaj);
    while (sayi < enAz || sayi > enCok) {
        sayi = sayiOku(enAz + " ile " + enCok + " arasında bir sayı yazın: ");
    }
    return sayi;
}
```

Overloading: aynı isim, farklı parametre. Yukarıdaki metodu çağırır, ek olarak sayının aralıkta olmasını ister.

#### `agirlikOku()`

```java
public double agirlikOku(String mesaj) {
    System.out.print(mesaj);
    while (true) {
        try {
            double agirlik = Double.parseDouble(scanner.nextLine().trim());
            if (agirlik > 0 && agirlik < Double.POSITIVE_INFINITY) {
                System.out.println();
                return agirlik;
            }
        } catch (NumberFormatException e) {
            // sayı değil, aşağıda tekrar sorulur
        }
        System.out.print("Sıfırdan büyük bir sayı yazın (örnek: 2.5): ");
    }
}
```

Satırı okur, `Double.parseDouble` ile ondalıklı sayıya çevirir. Harf veya virgül yazılırsa çevirme hata verir, `catch` bunu yakalar ve program çökmeden tekrar sorar. 0, eksi sayı, `NaN` ve `Infinity` de kabul edilmez. Ondalık ayırıcı noktadır (2.5).

[↑ Dosya listesine dön](#dosya-listesi)

---

### 18. Menu.java

Menülerin ortak kısmı.

#### Sınıf tanımı ve alanlar

```java
public abstract class Menu {

    protected Konsol konsol;
    private KargoSorgulama sorgulama;
```

`konsol` protected, çünkü alt menüler de kullanıyor.

#### Yapıcı

```java
public Menu(Konsol konsol, KargoSorgulama sorgulama) {
    this.konsol = konsol;
    this.sorgulama = sorgulama;
}
```

Nesneleri kendisi oluşturmaz, dışarıdan alır. Böylece bütün menüler aynı kayıtları kullanır.

#### Abstract metotlar

```java
protected abstract void secenekleriYaz();

protected abstract void secimiYap(int secim);
```

Her menünün seçenekleri farklı, o yüzden alt sınıflar yazar.

#### `calistir()`

```java
public void calistir() {
    int secim = -1;
    while (secim != 0) {
        secenekleriYaz();
        System.out.println("0) Geri dön");
        secim = konsol.sayiOku("Seçiminiz: ");
        if (secim != 0) {
            secimiYap(secim);
            System.out.println();
        }
    }
}
```

`0` yazılana kadar döner: seçenekleri gösterir, seçimi okur, işi yaptırır, sonra bir satır boşluk bırakır. `secim` ilk turda döngüye girilsin diye `-1` ile başlar.

#### `kargoSor()`

```java
protected KargoBilgisi kargoSor() {
    String takipNo = konsol.metinOku("Takip numarası: ");
    KargoBilgisi kargo = sorgulama.kargoBul(takipNo);
    if (kargo == null) {
        System.out.println("Bu takip numarasına ait kargo bulunamadı.");
    }
    return kargo;
}
```

Takip numarasını sorar, kargoyu arar. Bulamazsa mesaj yazar ve `null` döner.

#### `kargoSorgula()`

```java
protected void kargoSorgula() {
    KargoBilgisi kargo = kargoSor();
    if (kargo != null) {
        kargo.bilgileriGoster();
    }
}
```

#### `hareketleriGoster()`

```java
protected void hareketleriGoster() {
    KargoBilgisi kargo = kargoSor();
    if (kargo != null) {
        kargo.hareketleriGoster();
    }
}
```

İkisi de önce `null` kontrolü yapar. Olmayan kargonun metodunu çağırsaydık `NullPointerException` alırdık. `!=` "eşit değil" demek.

[↑ Dosya listesine dön](#dosya-listesi)

---

### 19. MusteriMenu.java

Gönderici ve alıcının ortak menüsü.

#### Sınıf tanımı ve alanlar

```java
public class MusteriMenu extends Menu {

    private String rol;
```

`rol`, başlıkta "Gönderici" mi "Alıcı" mı yazacağını tutar.

#### Yapıcı

```java
public MusteriMenu(String rol, Konsol konsol, KargoSorgulama sorgulama) {
    super(konsol, sorgulama);
    this.rol = rol;
}
```

Buraya `KargoSorgulama` geliyor, `KargoIslemleri` değil. Güncelleme metotları bu menüde yok.

#### `secenekleriYaz()`

```java
@Override
protected void secenekleriYaz() {
    System.out.println("=== " + rol + " Menüsü ===");
    System.out.println("1) Kargo sorgula");
    System.out.println("2) Hareket geçmişini göster");
}
```

#### `secimiYap()`

```java
@Override
protected void secimiYap(int secim) {
    if (secim == 1) {
        kargoSorgula();
    } else if (secim == 2) {
        hareketleriGoster();
    } else {
        System.out.println("Geçersiz seçim.");
    }
}
```

Seçime göre üst sınıftan gelen metotları çağırır. Onları burada tekrar yazmadık.

[↑ Dosya listesine dön](#dosya-listesi)

---

### 20. GorevliMenu.java

En uzun dosya, ama her metot tek bir iş yapıyor.

#### Sınıf tanımı ve alanlar

```java
public class GorevliMenu extends Menu {

    private KargoIslemleri kargoIslemleri;
    private KisiIslemleri kisiIslemleri;
    private KargoGorevlisi gorevli;
```

İlk iki alanın türü arayüz. Menü, kayıtların listede mi dosyada mı tutulduğunu bilmez.

#### Yapıcı

```java
public GorevliMenu(Konsol konsol, KargoIslemleri kargoIslemleri,
                   KisiIslemleri kisiIslemleri, KargoGorevlisi gorevli) {
    super(konsol, kargoIslemleri);
    this.kargoIslemleri = kargoIslemleri;
    this.kisiIslemleri = kisiIslemleri;
    this.gorevli = gorevli;
}
```

`super(...)` ortak kısmı `Menu`'ye verir. `KargoIslemleri`, `KargoSorgulama`'yı genişlettiği için oraya da verilebilir.

#### `secenekleriYaz()`

```java
@Override
protected void secenekleriYaz() {
    System.out.println("=== Kargo Görevlisi Menüsü ===");
    System.out.println("1) Gönderici ekle");
    System.out.println("2) Alıcı ekle");
    System.out.println("3) Kargo oluştur");
    System.out.println("4) Kargo durumu güncelle");
    System.out.println("5) Kargo sorgula");
    System.out.println("6) Hareket geçmişini göster");
}
```

#### `secimiYap()`

```java
@Override
protected void secimiYap(int secim) {
    if (secim == 1) {
        gondericiEkle();
    } else if (secim == 2) {
        aliciEkle();
    } else if (secim == 3) {
        kargoOlustur();
    } else if (secim == 4) {
        durumGuncelle();
    } else if (secim == 5) {
        kargoSorgula();
    } else if (secim == 6) {
        hareketleriGoster();
    } else {
        System.out.println("Geçersiz seçim.");
    }
}
```

Seçilen numaraya göre ilgili metodu çağırır. 5 ve 6 `Menu`'den gelir.

#### `gondericiEkle()`

```java
private void gondericiEkle() {
    String adSoyad = konsol.metinOku("Ad soyad: ");
    String telefon = konsol.metinOku("Telefon: ");
    String adres = konsol.metinOku("Adres: ");
    kisiIslemleri.gondericiEkle(new Gonderici(adSoyad, telefon, adres));
    System.out.println("Gönderici eklendi.");
}
```

#### `aliciEkle()`

```java
private void aliciEkle() {
    String adSoyad = konsol.metinOku("Ad soyad: ");
    String telefon = konsol.metinOku("Telefon: ");
    String adres = konsol.metinOku("Teslimat adresi: ");
    kisiIslemleri.aliciEkle(new Alici(adSoyad, telefon, adres));
    System.out.println("Alıcı eklendi.");
}
```

Bilgileri sorar, `new` ile nesne oluşturur, kayıtlara ekler.

#### `kargoOlustur()`: ön kontrol

```java
private void kargoOlustur() {
    if (kisiIslemleri.gondericiSayisi() == 0 || kisiIslemleri.aliciSayisi() == 0) {
        System.out.println("Önce en az bir gönderici ve bir alıcı ekleyin.");
        return;
```

Gönderici veya alıcı yoksa mesaj yazar ve `return` ile metottan çıkar.

#### Gönderici ve alıcı seçimi

```java
System.out.println("Göndericiler:");
kisiIslemleri.gondericileriListele();
int sira = konsol.sayiOku("Gönderici seçin: ", 1, kisiIslemleri.gondericiSayisi());
Gonderici gonderici = kisiIslemleri.gondericiGetir(sira);

System.out.println("Alıcılar:");
kisiIslemleri.alicilariListele();
sira = konsol.sayiOku("Alıcı seçin: ", 1, kisiIslemleri.aliciSayisi());
Alici alici = kisiIslemleri.aliciGetir(sira);
```

Listeleri gösterir ve seçtirir. `sayiOku(..., 1, sayı)` sadece listedeki numaraları kabul eder. `sira` ikinci kez kullanılırken başına `int` yazılmaz, çünkü değişken zaten var.

#### Kargo bilgileri

```java
String icerik = konsol.metinOku("Kargo içeriği: ");
double agirlik = konsol.agirlikOku("Ağırlık (kg): ");
String sube = konsol.metinOku("Kabul eden şube: ");
int tur = konsol.sayiOku("Kargo türü (1: Standart, 2: Hızlı): ", 1, 2);
```

Kalan bilgileri sorar.

#### Nesnenin oluşturulması

```java
Kargo kargo;
if (tur == 1) {
    kargo = new StandartKargo(gonderici, alici, icerik, agirlik, sube, gorevli.getAdSoyad());
} else {
    kargo = new HizliKargo(gonderici, alici, icerik, agirlik, sube, gorevli.getAdSoyad());
}
kargoIslemleri.kargoEkle(kargo);
```

**Upcasting:** değişkenin türü `Kargo`, içindeki nesne `StandartKargo` veya `HizliKargo`. Sonra kargo listeye eklenir.

#### Sonucun yazılması

```java
System.out.println("Kargo oluşturuldu. Takip numarası: " + kargo.getTakipNo());
System.out.println("Ücret: " + kargo.ucretHesapla() + " TL");
```

Takip numarasını ve ücreti yazar. Ücret, nesnenin türüne göre hesaplanır.

#### Hızlı kargo kontrolü

```java
    if (kargo instanceof HizliKargo) {
        HizliKargo hizliKargo = (HizliKargo) kargo;
        hizliKargo.oncelikNotuGoster();
    }
}
```

**Downcasting:** `instanceof` "bu kargo gerçekten hızlı kargo mu?" diye sorar. Evetse `(HizliKargo) kargo` ile türünü çevirip sadece onda olan metodu çağırırız.

#### `durumGuncelle()`: kargonun bulunması

```java
private void durumGuncelle() {
    KargoBilgisi kargo = kargoSor();
    if (kargo == null) {
        return;
    }
    System.out.println("Güncel durum: " + kargo.getDurum());
```

Kargoyu bulur. Yoksa çıkar, çünkü mesajı `kargoSor()` zaten yazdı.

#### İşlemi bitmiş mi?

```java
if (kargo.islemiBittiMi()) {
    System.out.println("Bu kargonun işlemi bitmiş, durumu değiştirilemez.");
    return;
}
```

Teslim veya iade edilmişse devam etmez.

#### Yeni durumun sorulması

```java
System.out.println();
System.out.println("1) " + KargoDurumu.TRANSFER_MERKEZINDE);
System.out.println("2) " + KargoDurumu.DAGITIMDA);
System.out.println("3) " + KargoDurumu.TESLIM_EDILDI);
System.out.println("4) " + KargoDurumu.IADE_EDILDI);
int secim = konsol.sayiOku("Yeni durum: ", 1, 4);
String konum = konsol.metinOku("Konum: ");
```

Yeni durumu ve konumu sorar.

#### Numaranın duruma çevrilmesi

```java
String yeniDurum;
if (secim == 1) {
    yeniDurum = KargoDurumu.TRANSFER_MERKEZINDE;
} else if (secim == 2) {
    yeniDurum = KargoDurumu.DAGITIMDA;
} else if (secim == 3) {
    yeniDurum = KargoDurumu.TESLIM_EDILDI;
} else {
    yeniDurum = KargoDurumu.IADE_EDILDI;
}
```

Seçilen numarayı durum yazısına çevirir.

#### Güncelleme ve sonuç

```java
    boolean basarili = kargoIslemleri.durumGuncelle(kargo.getTakipNo(), yeniDurum,
            konum, gorevli.getAdSoyad());
    if (basarili) {
        System.out.println("Durum güncellendi.");
    } else {
        System.out.println("Durum güncellenemedi.");
    }
}
```

Güncellemeyi yaptırır, dönen sonuca göre mesaj yazar.

[↑ Dosya listesine dön](#dosya-listesi)

---

### 21. Main.java

Program buradan başlar.

#### Sınıf ve `main()`

```java
public class Main {

    public static void main(String[] args) {
```

Java programı `main` metodundan başlatır. `static`, çünkü henüz hiç nesne yokken çalışması gerekir.

#### Nesnelerin oluşturulması

```java
Konsol konsol = new Konsol();
KisiIslemleri kisiIslemleri = new KisiKayitlari();
KargoIslemleri kargoIslemleri = new KargoServisi();
```

Nesneler bir kere oluşturulur ve bütün menülere verilir. Solda arayüz, sağda onu uygulayan sınıf var.

#### Hazır görevli

```java
KargoGorevlisi gorevli = new KargoGorevlisi("Ahmet Yılmaz", "05550000000", "1234");
```

Hazır görevli, şifresi `1234`.

#### Ana menü

```java
int secim = -1;
while (secim != 0) {
    System.out.println("=== KARGO TAKİP SİSTEMİ ===");
    System.out.println("1) Kargo görevlisi");
    System.out.println("2) Gönderici");
    System.out.println("3) Alıcı");
    System.out.println("0) Çıkış");
    secim = konsol.sayiOku("Rolünüzün numarasını yazın: ", 0, 3);
```

Çıkış (`0`) seçilene kadar ana menüyü gösterir. Sadece 0-3 arası kabul edilir.

#### Role göre menü

```java
Menu menu = null;
if (secim == 1) {
    System.out.println("Görevli menüsüne girmek için şifre gerekiyor.");
    String sifre = konsol.metinOku("Görevli şifresini yazın: ");
    if (gorevli.sifreDogruMu(sifre)) {
        menu = new GorevliMenu(konsol, kargoIslemleri, kisiIslemleri, gorevli);
    } else {
        System.out.println("Şifre yanlış, rol seçimine dönülüyor.");
        System.out.println();
    }
} else if (secim == 2) {
    menu = new MusteriMenu("Gönderici", konsol, kargoIslemleri);
} else if (secim == 3) {
    menu = new MusteriMenu("Alıcı", konsol, kargoIslemleri);
}
```

Role göre menü seçilir. Değişkenin türü `Menu`, nesne role göre değişir (çok biçimlilik). Şifre yanlışsa `menu` `null` kalır.

#### Menünün çalıştırılması

```java
            if (menu != null) {
                menu.calistir();
            }
        }
        System.out.println("Program kapatıldı.");
    }
}
```

Menü seçildiyse çalıştırılır. O menüden `0` ile çıkınca buraya, rol seçimine dönülür. Döngü bitince program kapanır.

[↑ Dosya listesine dön](#dosya-listesi)

---

## Ücret hesaplama nasıl çalışıyor?

1. `Kargo` sınıfında `ucretHesapla()` abstract, yani hesabı yazılmamış.
2. `StandartKargo` ve `HizliKargo` kendi hesabını yazıyor.
3. `kargo.ucretHesapla()` çağrılınca nesne hangi türdeyse onun hesabı çalışıyor.

Yeni bir tür eklemek istersek `Kargo`'dan türeyen yeni bir sınıf yazıp `GorevliMenu` içindeki tür seçimine eklememiz yeterli. `Kargo` ve `KargoServisi` değişmez.

---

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

---

## Kodda kafa karıştırabilecek yerler

### `.dat` dosyaları nerede?

Programı çalıştırdığın klasörde oluşur (`cd src` ile çalıştırınca `src` içinde). Kayıtları sıfırlamak için üç `.dat` dosyasını silmek yeterli. `Kisi`, `Kargo` veya `KargoHareketi` sınıflarının alanları değişirse eski dosyalar okunamaz.

### `scanner.nextLine()` neden fazladan yazılmış?

`nextInt()` sayıyı okur ama Enter'ı bırakır. Temizlemezsek sonraki yazı sorusu boş geçilir.

### `hasNextInt()` ne yapıyor?

Yazılan şey tam sayı mı diye bakar. Böylece harf yazılınca program çökmez, tekrar sorar.

### `Locale.US` ne işe yarıyor?

`Scanner` sayıları her bilgisayarda aynı biçimde okusun diye var.

### Ağırlığa `2,5` yazınca neden kabul etmiyor?

`Double.parseDouble` ondalık ayırıcı olarak yalnızca noktayı tanır. Program tekrar sorar, `2.5` yazılır.

### Neden `==` değil `equals`?

`String` bir nesnedir. `==` aynı nesne mi diye bakar, `equals` içindeki yazıyı karşılaştırır. `equalsIgnoreCase` ayrıca büyük küçük harfi önemsemez, `krg1001` yazsan da bulur.

### `sira - 1` neden var?

Ekrandaki liste 1'den, `ArrayList` ise 0'dan başlar.

### `kargoBul()` neden `null` dönebiliyor?

Kargo bulunamadı demek. Kullanmadan önce `if (kargo != null)` diye bakıyoruz, yoksa program hata verir.

---

## UML çizgileri ne demek?

| Çizgi | Anlamı | Projeden örnek |
|---|---|---|
| Düz çizgi, boş üçgen | Kalıtım (`extends`) | `Alici` → `Kisi` |
| Kesik çizgi, boş üçgen | Arayüzü uygular (`implements`) | `KargoServisi` → `KargoIslemleri` |
| Dolu elmas | Composition | `Kargo` → `KargoHareketi` |
| Boş elmas | Aggregation | `Kargo` → `Gonderici` |
| Düz ok | Alanında tutar, kullanır | `Menu` → `Konsol` |
| Kesik ok | Bağımlılık | `Main` → `Menu` |

Çizgilerin ucundaki `1` ve `N` sayıyı gösterir: 1 kargonun N hareketi vardır. N "birden çok" demektir.

---

## Sunumda sorulabilecek sorular

Önce cevabı kendin söyle, sonra aç.

<details>
<summary>Takip numarası nasıl benzersiz oluyor?</summary>

`sayac` static olduğu için bütün kargolar aynı sayacı paylaşır. Her yeni kargoda bir artar, aynı numara iki kere çıkmaz.
</details>

<details>
<summary>Program kapanınca kayıtlar neden silinmiyor?</summary>

Her ekleme ve güncellemeden sonra listeler `.dat` dosyalarına yazılıyor (serileştirme). Program açılırken geri okunuyor.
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

Menü, kargoların nasıl saklandığını bilmez. Dosyaya kaydetme eklenirken menü sınıfları hiç değişmedi. Buna zayıf coupling denir.
</details>
