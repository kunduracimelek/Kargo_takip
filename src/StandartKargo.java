public class StandartKargo extends Kargo {

    // Fiyatlar sabit, değişirse sadece burası düzeltilir.
    private static final double ACILIS_UCRETI = 50;
    private static final double KG_UCRETI = 10;

    public StandartKargo(Gonderici gonderici, Alici alici, String icerik, double agirlik,
                         String sube, String gorevliAdi) {
        super(gonderici, alici, icerik, agirlik, sube, gorevliAdi);
    }

    @Override
    public String getTur() {
        return "Standart kargo";
    }

    // agirlik private olduğu için getter ile alıyoruz.
    @Override
    public double ucretHesapla() {
        return ACILIS_UCRETI + getAgirlik() * KG_UCRETI;
    }
}
