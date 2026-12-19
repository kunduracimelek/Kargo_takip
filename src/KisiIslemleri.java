// Kişi kayıtlarıyla ilgili işlemler.
public interface KisiIslemleri {

    void gondericiEkle(Gonderici gonderici);

    void aliciEkle(Alici alici);

    int gondericiSayisi();

    int aliciSayisi();

    void gondericileriListele();

    void alicilariListele();

    // Listede görünen sıra numarasına göre kişiyi verir.
    Gonderici gondericiGetir(int sira);

    Alici aliciGetir(int sira);
}
