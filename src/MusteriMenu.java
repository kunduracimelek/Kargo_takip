// Gönderici ve alıcının yetkisi aynı olduğu için ikisi de bu menüyü kullanır.
// Buraya KargoIslemleri değil KargoSorgulama verilir,
// bu yüzden kargo ekleme ve güncelleme metotları bu menüde çağrılamaz.
public class MusteriMenu extends Menu {

    private String rol;

    public MusteriMenu(String rol, Konsol konsol, KargoSorgulama sorgulama) {
        super(konsol, sorgulama);
        this.rol = rol;
    }

    @Override
    protected void secenekleriYaz() {
        System.out.println("=== " + rol + " Menüsü ===");
        System.out.println("1) Kargo sorgula");
        System.out.println("2) Hareket geçmişini göster");
    }

    @Override
    protected void secimiYap(int secim) {
        if (secim == 1) {
            kargoSorgula();
        } else if (secim == 2) {
            hareketleriGoster();
        } else {
            System.out.println("Geçersiz seçim.");
        }
    }
}
