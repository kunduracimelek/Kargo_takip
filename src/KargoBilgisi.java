// Kargonun sadece görüntülenebilen kısmı. Menüler kargoyu bu arayüzle görür.
// Durumu değiştiren metotlar burada olmadığı için gönderici ve alıcı değişiklik yapamaz.
public interface KargoBilgisi {

    String getTakipNo();

    String getDurum();

    boolean islemiBittiMi();

    void bilgileriGoster();

    void hareketleriGoster();
}
