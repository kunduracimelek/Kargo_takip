import java.io.Serializable;

// SOYUTLAMA: Kisi abstract olduğu için nesnesi oluşturulamaz (new Kisi yazılamaz).
// Gönderici, alıcı ve görevlinin ortak özellikleri burada toplandı.
public abstract class Kisi implements Serializable {

    // KAPSÜLLEME: alanlar private, dışarıdan sadece getter ile okunur.
    // Setter yazmadık, bu yüzden alanlar salt okunur.
    private String adSoyad;
    private String telefon;

    public Kisi(String adSoyad, String telefon) {
        this.adSoyad = adSoyad;
        this.telefon = telefon;
    }

    // Abstract metot: gövdesi yok, her alt sınıf kendine göre yazmak zorunda.
    public abstract String getRol();

    public String getAdSoyad() {
        return adSoyad;
    }

    public void bilgileriGoster() {
        System.out.println(getRol() + ": " + adSoyad + " - Telefon: " + telefon);
    }
}
