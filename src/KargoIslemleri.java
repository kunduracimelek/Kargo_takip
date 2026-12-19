// Görevlinin işlemleri. Bir arayüz başka bir arayüzü extends ile genişletebilir,
// bu yüzden görevli kargoBul() metodunu da kullanabilir.
public interface KargoIslemleri extends KargoSorgulama {

    void kargoEkle(Kargo kargo);

    // İşlem yapılamazsa false döner.
    boolean durumGuncelle(String takipNo, String yeniDurum, String konum, String gorevliAdi);
}
