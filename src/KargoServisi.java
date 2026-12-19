import java.util.ArrayList;

// Kargoları listede tutar, arama ve güncelleme işlemlerini yapar.
public class KargoServisi implements KargoIslemleri {

    // StandartKargo ve HizliKargo aynı listede durabiliyor, çünkü ikisi de Kargo.
    private ArrayList<Kargo> kargolar = new ArrayList<>();

    @Override
    public void kargoEkle(Kargo kargo) {
        kargolar.add(kargo);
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
        return kargo.durumGuncelle(yeniDurum, konum, gorevliAdi);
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
