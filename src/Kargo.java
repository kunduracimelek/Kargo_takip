import java.io.Serializable;
import java.util.ArrayList;

// abstract, çünkü her kargo ya standart ya da hızlıdır ve ücreti türüne göre değişir.
public abstract class Kargo implements KargoBilgisi, Serializable {

    // static: sayaç sınıfa aittir, bütün kargolar aynı sayacı paylaşır.
    // Her yeni kargoda bir arttığı için takip numaraları benzersiz olur.
    private static int sayac = 1000;

    private String takipNo;
    private Gonderici gonderici; // AGGREGATION (has-a): gönderici kargo olmadan da vardır
    private Alici alici;
    private String icerik;
    private double agirlik;
    private ArrayList<KargoHareketi> hareketler; // COMPOSITION: hareketler kargoya aittir

    public Kargo(Gonderici gonderici, Alici alici, String icerik, double agirlik,
                 String sube, String gorevliAdi) {
        sayac++;
        this.takipNo = "KRG" + sayac;
        this.gonderici = gonderici;
        this.alici = alici;
        this.icerik = icerik;
        this.agirlik = agirlik;
        this.hareketler = new ArrayList<>();
        // İlk hareket burada eklenir, böylece durumu olmayan kargo olamaz.
        hareketler.add(new KargoHareketi(KargoDurumu.KABUL_EDILDI, sube, gorevliAdi));
    }

    // static alanlar dosyaya kaydedilmez. Kayıtlar yüklenince sayaç buradan
    // ilerletilir, yoksa numaralar yine KRG1001'den başlardı.
    public static void sayaciAyarla(int kargoSayisi) {
        sayac = 1000 + kargoSayisi;
    }

    // Alt sınıflar bu iki metodu yazmak zorunda.
    public abstract String getTur();

    public abstract double ucretHesapla();

    @Override
    public String getTakipNo() {
        return takipNo;
    }

    public double getAgirlik() {
        return agirlik;
    }

    // Durum için ayrı değişken yok, listedeki son hareketin durumu güncel durumdur.
    @Override
    public String getDurum() {
        KargoHareketi sonHareket = hareketler.get(hareketler.size() - 1);
        return sonHareket.getDurum();
    }

    @Override
    public boolean islemiBittiMi() {
        return getDurum().equals(KargoDurumu.TESLIM_EDILDI)
                || getDurum().equals(KargoDurumu.IADE_EDILDI);
    }

    // setDurum() yerine bu metot var, çünkü her değişiklik log olarak da kaydedilmeli.
    // Teslim veya iade edilmiş kargonun durumu artık değiştirilemez.
    public boolean durumGuncelle(String yeniDurum, String konum, String gorevliAdi) {
        if (islemiBittiMi()) {
            return false;
        }
        hareketler.add(new KargoHareketi(yeniDurum, konum, gorevliAdi));
        return true;
    }

    // ÇOK BİÇİMLİLİK: getTur() ve ucretHesapla() burada çağrılıyor ama nesne
    // StandartKargo ise onunki, HizliKargo ise onunki çalışıyor.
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

    @Override
    public void hareketleriGoster() {
        System.out.println("--- " + takipNo + " hareket geçmişi ---");
        for (KargoHareketi hareket : hareketler) {
            hareket.bilgileriGoster();
        }
    }
}
