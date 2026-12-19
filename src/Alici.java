public class Alici extends Kisi {

    private String teslimatAdresi;

    public Alici(String adSoyad, String telefon, String teslimatAdresi) {
        super(adSoyad, telefon);
        this.teslimatAdresi = teslimatAdresi;
    }

    @Override
    public String getRol() {
        return "Alıcı";
    }

    @Override
    public void bilgileriGoster() {
        super.bilgileriGoster();
        System.out.println("  Teslimat adresi: " + teslimatAdresi);
    }
}
