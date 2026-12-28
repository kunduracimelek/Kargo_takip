import java.util.ArrayList;

// Gönderici ve alıcıları tutar. KargoServisi'nden ayrı, çünkü her sınıfın
// tek bir görevi olmalı (yüksek cohesion).
public class KisiKayitlari implements KisiIslemleri {

    private ArrayList<Gonderici> gondericiler;
    private ArrayList<Alici> alicilar;

    // Program açılırken önceki kayıtlar dosyadan yüklenir.
    @SuppressWarnings("unchecked")
    public KisiKayitlari() {
        gondericiler = (ArrayList<Gonderici>) VeriDosyasi.oku("gondericiler.dat",
                new ArrayList<Gonderici>());
        alicilar = (ArrayList<Alici>) VeriDosyasi.oku("alicilar.dat", new ArrayList<Alici>());
    }

    @Override
    public void gondericiEkle(Gonderici gonderici) {
        gondericiler.add(gonderici);
        VeriDosyasi.yaz("gondericiler.dat", gondericiler);
    }

    @Override
    public void aliciEkle(Alici alici) {
        alicilar.add(alici);
        VeriDosyasi.yaz("alicilar.dat", alicilar);
    }

    @Override
    public int gondericiSayisi() {
        return gondericiler.size();
    }

    @Override
    public int aliciSayisi() {
        return alicilar.size();
    }

    @Override
    public void gondericileriListele() {
        for (int i = 0; i < gondericiler.size(); i++) {
            System.out.println((i + 1) + ") " + gondericiler.get(i).getAdSoyad());
        }
    }

    @Override
    public void alicilariListele() {
        for (int i = 0; i < alicilar.size(); i++) {
            System.out.println((i + 1) + ") " + alicilar.get(i).getAdSoyad());
        }
    }

    // Ekranda sıra 1'den, listede 0'dan başladığı için 1 çıkarıyoruz.
    @Override
    public Gonderici gondericiGetir(int sira) {
        return gondericiler.get(sira - 1);
    }

    @Override
    public Alici aliciGetir(int sira) {
        return alicilar.get(sira - 1);
    }
}
