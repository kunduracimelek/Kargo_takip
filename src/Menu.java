// Menülerin ortak kısmı. Seçenekler her menüde farklı olduğu için
// secenekleriYaz() ve secimiYap() abstract, gerisi ortak.
public abstract class Menu {

    // protected: alt sınıflar da kullanabilsin diye.
    protected Konsol konsol;
    private KargoSorgulama sorgulama;

    public Menu(Konsol konsol, KargoSorgulama sorgulama) {
        this.konsol = konsol;
        this.sorgulama = sorgulama;
    }

    protected abstract void secenekleriYaz();

    protected abstract void secimiYap(int secim);

    public void calistir() {
        int secim = -1;
        while (secim != 0) {
            secenekleriYaz();
            System.out.println("0) Geri dön");
            secim = konsol.sayiOku("Seçiminiz: ");
            if (secim != 0) {
                secimiYap(secim); // hangi menü açıksa onun metodu çalışır
                System.out.println();
            }
        }
    }

    protected KargoBilgisi kargoSor() {
        String takipNo = konsol.metinOku("Takip numarası: ");
        KargoBilgisi kargo = sorgulama.kargoBul(takipNo);
        if (kargo == null) {
            System.out.println("Bu takip numarasına ait kargo bulunamadı.");
        }
        return kargo;
    }

    protected void kargoSorgula() {
        KargoBilgisi kargo = kargoSor();
        if (kargo != null) {
            kargo.bilgileriGoster();
        }
    }

    protected void hareketleriGoster() {
        KargoBilgisi kargo = kargoSor();
        if (kargo != null) {
            kargo.hareketleriGoster();
        }
    }
}
