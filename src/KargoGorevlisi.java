public class KargoGorevlisi extends Kisi {

    private String sifre;

    public KargoGorevlisi(String adSoyad, String telefon, String sifre) {
        super(adSoyad, telefon);
        this.sifre = sifre;
    }

    @Override
    public String getRol() {
        return "Kargo Görevlisi";
    }

    // getSifre() yok, çünkü şifre dışarı verilmemeli.
    // Sadece girilen şifrenin doğru olup olmadığını söylüyoruz.
    public boolean sifreDogruMu(String girilenSifre) {
        return sifre.equals(girilenSifre);
    }
}
