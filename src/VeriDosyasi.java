import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

// Listeleri dosyaya yazar ve dosyadan okur. Nesneler olduğu gibi kaydedilir
// (serileştirme), bunun için sınıflarının Serializable olması gerekir.
public class VeriDosyasi {

    // Dosya henüz yoksa verilen boş listeyi döndürür.
    public static Object oku(String dosyaAdi, Object bosListe) {
        File dosya = new File(dosyaAdi);
        if (!dosya.exists()) {
            return bosListe;
        }
        try (ObjectInputStream giris = new ObjectInputStream(new FileInputStream(dosya))) {
            return giris.readObject();
        } catch (Exception e) {
            // Boş listeyle devam etseydik ilk kayıtta eski verilerin üzerine yazılırdı.
            System.out.println("HATA: " + dosya.getAbsolutePath() + " dosyası okunamadı.");
            System.out.println("Kayıtlar kaybolmasın diye program durduruldu.");
            System.out.println("Dosyayı başka bir klasöre taşıyıp programı yeniden başlatın.");
            System.exit(1);
            return null; // buraya gelinmez, derleyici istiyor
        }
    }

    public static void yaz(String dosyaAdi, Object liste) {
        // Önce geçici dosyaya yazılır. Yazma yarıda kalırsa asıl dosya bozulmaz.
        File gecici = new File(dosyaAdi + ".tmp");
        try {
            try (ObjectOutputStream cikis = new ObjectOutputStream(new FileOutputStream(gecici))) {
                cikis.writeObject(liste);
            }
            Files.move(gecici.toPath(), new File(dosyaAdi).toPath(),
                    StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            System.out.println("UYARI: " + dosyaAdi + " dosyasına yazılamadı. "
                    + "Son değişiklik program kapanınca kaybolabilir.");
        }
    }
}
