import java.util.Locale;
import java.util.Scanner;

// Klavyeden veri okuma işleri burada.
public class Konsol {

    private Scanner scanner = new Scanner(System.in);

    public Konsol() {
        // Ondalıklı sayılar her bilgisayarda noktayla yazılsın diye (2.5 gibi).
        scanner.useLocale(Locale.US);
    }

    public String metinOku(String mesaj) {
        System.out.print(mesaj);
        String metin = scanner.nextLine().trim(); // trim baştaki ve sondaki boşlukları siler
        while (metin.isEmpty()) {
            System.out.print("Boş bırakılamaz, tekrar yazın: ");
            metin = scanner.nextLine().trim();
        }
        System.out.println(); // ekranda bir satır boşluk kalsın
        return metin;
    }

    public int sayiOku(String mesaj) {
        System.out.print(mesaj);
        // hasNextInt(): yazılan şey tam sayı mı? Değilse program çökmeden tekrar sorar.
        while (!scanner.hasNextInt()) {
            scanner.nextLine();
            System.out.print("Lütfen sayı yazın: ");
        }
        int sayi = scanner.nextInt();
        scanner.nextLine(); // nextInt satır sonunu okumaz, kalan Enter'ı temizliyoruz
        System.out.println(); // ekranda bir satır boşluk kalsın
        return sayi;
    }

    // OVERLOADING: aynı isim, farklı parametreler. Sayının aralıkta olmasını da ister.
    public int sayiOku(String mesaj, int enAz, int enCok) {
        int sayi = sayiOku(mesaj);
        while (sayi < enAz || sayi > enCok) {
            sayi = sayiOku(enAz + " ile " + enCok + " arasında bir sayı yazın: ");
        }
        return sayi;
    }

    public double agirlikOku(String mesaj) {
        System.out.print(mesaj);
        double agirlik = 0;
        while (agirlik <= 0) {
            if (scanner.hasNextDouble()) {
                agirlik = scanner.nextDouble();
            }
            scanner.nextLine();
            if (agirlik <= 0) {
                System.out.print("Sıfırdan büyük bir sayı yazın (örnek: 2.5): ");
            }
        }
        System.out.println(); // ekranda bir satır boşluk kalsın
        return agirlik;
    }
}
