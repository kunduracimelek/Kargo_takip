// KALITIM: Gonderici bir Kisi'dir (is-a ilişkisi).
public class Gonderici extends Kisi {

    private String adres;

    public Gonderici(String adSoyad, String telefon, String adres) {
        super(adSoyad, telefon); // üst sınıfın yapıcısı
        this.adres = adres;
    }

    @Override
    public String getRol() {
        return "Gönderici";
    }

    // OVERRIDING: üst sınıfın metodunu çağırıp üstüne adresi ekliyoruz.
    @Override
    public void bilgileriGoster() {
        super.bilgileriGoster();
        System.out.println("  Adres: " + adres);
    }
}
