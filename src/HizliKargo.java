public class HizliKargo extends Kargo {

    private static final double ACILIS_UCRETI = 80;
    private static final double KG_UCRETI = 15;

    public HizliKargo(Gonderici gonderici, Alici alici, String icerik, double agirlik,
                      String sube, String gorevliAdi) {
        super(gonderici, alici, icerik, agirlik, sube, gorevliAdi);
    }

    @Override
    public String getTur() {
        return "Hızlı kargo";
    }

    @Override
    public double ucretHesapla() {
        return ACILIS_UCRETI + getAgirlik() * KG_UCRETI;
    }

    // Sadece hızlı kargoda olan metot, Kargo sınıfında yok.
    public void oncelikNotuGoster() {
        System.out.println("Not: Hızlı kargo, öncelikli olarak yola çıkarılmalı.");
    }
}
