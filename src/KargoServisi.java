import java.util.ArrayList;

// Kargoları listede tutar, arama ve güncelleme işlemlerini yapar.
// Her değişiklikten sonra listeyi dosyaya kaydeder.
public class KargoServisi implements KargoIslemleri {

    // StandartKargo ve HizliKargo aynı listede durabiliyor, çünkü ikisi de Kargo.
    private ArrayList<Kargo> kargolar;

    @SuppressWarnings("unchecked") // dosyadan Object gelir, listeye biz çeviriyoruz
    public KargoServisi() {
        kargolar = (ArrayList<Kargo>) VeriDosyasi.oku("kargolar.dat", new ArrayList<Kargo>());
        Kargo.sayaciAyarla(kargolar.size()); // kargo silinmediği için sayı yeterli
    }

    @Override
    public void kargoEkle(Kargo kargo) {
        kargolar.add(kargo);
        kaydet();
    }

    @Override
    public KargoBilgisi kargoBul(String takipNo) {
        return listedeAra(takipNo);
    }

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

    private void kaydet() {
        VeriDosyasi.yaz("kargolar.dat", kargolar);
    }

    // private: bu metodu sadece bu sınıf kullanıyor.
    private Kargo listedeAra(String takipNo) {
        for (Kargo kargo : kargolar) {
            // Büyük küçük harf fark etmesin diye equalsIgnoreCase kullandık.
            if (kargo.getTakipNo().equalsIgnoreCase(takipNo)) {
                return kargo;
            }
        }
        return null;
    }
}
