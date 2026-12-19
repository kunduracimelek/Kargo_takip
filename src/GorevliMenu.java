public class GorevliMenu extends Menu {

    // Alanların türü sınıf değil arayüz. Menü, kayıtların nasıl saklandığını
    // bilmez (zayıf coupling).
    private KargoIslemleri kargoIslemleri;
    private KisiIslemleri kisiIslemleri;
    private KargoGorevlisi gorevli;

    public GorevliMenu(Konsol konsol, KargoIslemleri kargoIslemleri,
                       KisiIslemleri kisiIslemleri, KargoGorevlisi gorevli) {
        super(konsol, kargoIslemleri);
        this.kargoIslemleri = kargoIslemleri;
        this.kisiIslemleri = kisiIslemleri;
        this.gorevli = gorevli;
    }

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

    private void gondericiEkle() {
        String adSoyad = konsol.metinOku("Ad soyad: ");
        String telefon = konsol.metinOku("Telefon: ");
        String adres = konsol.metinOku("Adres: ");
        kisiIslemleri.gondericiEkle(new Gonderici(adSoyad, telefon, adres));
        System.out.println("Gönderici eklendi.");
    }

    private void aliciEkle() {
        String adSoyad = konsol.metinOku("Ad soyad: ");
        String telefon = konsol.metinOku("Telefon: ");
        String adres = konsol.metinOku("Teslimat adresi: ");
        kisiIslemleri.aliciEkle(new Alici(adSoyad, telefon, adres));
        System.out.println("Alıcı eklendi.");
    }

    private void kargoOlustur() {
        if (kisiIslemleri.gondericiSayisi() == 0 || kisiIslemleri.aliciSayisi() == 0) {
            System.out.println("Önce en az bir gönderici ve bir alıcı ekleyin.");
            return;
        }

        System.out.println("Göndericiler:");
        kisiIslemleri.gondericileriListele();
        int sira = konsol.sayiOku("Gönderici seçin: ", 1, kisiIslemleri.gondericiSayisi());
        Gonderici gonderici = kisiIslemleri.gondericiGetir(sira);

        System.out.println("Alıcılar:");
        kisiIslemleri.alicilariListele();
        sira = konsol.sayiOku("Alıcı seçin: ", 1, kisiIslemleri.aliciSayisi());
        Alici alici = kisiIslemleri.aliciGetir(sira);

        String icerik = konsol.metinOku("Kargo içeriği: ");
        double agirlik = konsol.agirlikOku("Ağırlık (kg): ");
        String sube = konsol.metinOku("Kabul eden şube: ");
        int tur = konsol.sayiOku("Kargo türü (1: Standart, 2: Hızlı): ", 1, 2);

        // UPCASTING: alt sınıfın nesnesi üst sınıf türündeki değişkende tutuluyor.
        Kargo kargo;
        if (tur == 1) {
            kargo = new StandartKargo(gonderici, alici, icerik, agirlik, sube, gorevli.getAdSoyad());
        } else {
            kargo = new HizliKargo(gonderici, alici, icerik, agirlik, sube, gorevli.getAdSoyad());
        }
        kargoIslemleri.kargoEkle(kargo);

        System.out.println("Kargo oluşturuldu. Takip numarası: " + kargo.getTakipNo());
        System.out.println("Ücret: " + kargo.ucretHesapla() + " TL");

        // DOWNCASTING: oncelikNotuGoster() sadece HizliKargo'da var.
        // Önce instanceof ile kontrol ediyoruz, yoksa ClassCastException alabilirdik.
        if (kargo instanceof HizliKargo) {
            HizliKargo hizliKargo = (HizliKargo) kargo;
            hizliKargo.oncelikNotuGoster();
        }
    }

    private void durumGuncelle() {
        KargoBilgisi kargo = kargoSor();
        if (kargo == null) {
            return;
        }
        System.out.println("Güncel durum: " + kargo.getDurum());
        if (kargo.islemiBittiMi()) {
            System.out.println("Bu kargonun işlemi bitmiş, durumu değiştirilemez.");
            return;
        }

        System.out.println();
        System.out.println("1) " + KargoDurumu.TRANSFER_MERKEZINDE);
        System.out.println("2) " + KargoDurumu.DAGITIMDA);
        System.out.println("3) " + KargoDurumu.TESLIM_EDILDI);
        System.out.println("4) " + KargoDurumu.IADE_EDILDI);
        int secim = konsol.sayiOku("Yeni durum: ", 1, 4);
        String konum = konsol.metinOku("Konum: ");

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

        boolean basarili = kargoIslemleri.durumGuncelle(kargo.getTakipNo(), yeniDurum,
                konum, gorevli.getAdSoyad());
        if (basarili) {
            System.out.println("Durum güncellendi.");
        } else {
            System.out.println("Durum güncellenemedi.");
        }
    }
}
