// Program buradan başlar. Kayıtlar listede tutulur ve dosyaya da yazılır,
// bu yüzden program kapanınca kaybolmaz.
public class Main {

    public static void main(String[] args) {
        Konsol konsol = new Konsol();
        // Değişkenlerin türü arayüz, nesneler ise bu arayüzleri uygulayan sınıflar.
        KisiIslemleri kisiIslemleri = new KisiKayitlari();
        KargoIslemleri kargoIslemleri = new KargoServisi();

        // Sistemde hazır bulunan görevli (şifresi 1234)
        KargoGorevlisi gorevli = new KargoGorevlisi("Ahmet Yılmaz", "05550000000", "1234");

        int secim = -1;
        while (secim != 0) {
            System.out.println("=== KARGO TAKİP SİSTEMİ ===");
            System.out.println("1) Kargo görevlisi");
            System.out.println("2) Gönderici");
            System.out.println("3) Alıcı");
            System.out.println("0) Çıkış");
            secim = konsol.sayiOku("Rolünüzün numarasını yazın: ", 0, 3);

            // ÇOK BİÇİMLİLİK: değişken Menu türünde, içindeki nesne role göre değişiyor.
            Menu menu = null;
            if (secim == 1) {
                System.out.println("Görevli menüsüne girmek için şifre gerekiyor.");
                String sifre = konsol.metinOku("Görevli şifresini yazın: ");
                if (gorevli.sifreDogruMu(sifre)) {
                    menu = new GorevliMenu(konsol, kargoIslemleri, kisiIslemleri, gorevli);
                } else {
                    System.out.println("Şifre yanlış, rol seçimine dönülüyor.");
                    System.out.println();
                }
            } else if (secim == 2) {
                menu = new MusteriMenu("Gönderici", konsol, kargoIslemleri);
            } else if (secim == 3) {
                menu = new MusteriMenu("Alıcı", konsol, kargoIslemleri);
            }

            if (menu != null) {
                menu.calistir();
            }
        }
        System.out.println("Program kapatıldı.");
    }
}
