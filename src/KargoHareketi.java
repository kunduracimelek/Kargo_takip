import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// Tek bir log kaydı. Kargonun durumu her değiştiğinde yeni bir nesne oluşur.
public class KargoHareketi implements Serializable {

    private String durum;
    private String konum;
    private String gorevliAdi;
    private String tarih;

    public KargoHareketi(String durum, String konum, String gorevliAdi) {
        this.durum = durum;
        this.konum = konum;
        this.gorevliAdi = gorevliAdi;
        // O anki tarih ve saat, gün.ay.yıl saat:dakika şeklinde yazıya çevrilir.
        this.tarih = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm"));
    }

    public String getDurum() {
        return durum;
    }

    public void bilgileriGoster() {
        System.out.println(tarih + " | " + durum + " | " + konum + " | Görevli: " + gorevliAdi);
    }
}
