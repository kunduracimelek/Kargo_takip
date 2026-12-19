// Gönderici ve alıcının yapabildiği tek işlem: takip numarasıyla kargo bulmak.
public interface KargoSorgulama {

    // Kargo yoksa null döner.
    KargoBilgisi kargoBul(String takipNo);
}
