// Kargonun durumları. static final oldukları için sabittirler,
// nesne oluşturmadan KargoDurumu.DAGITIMDA şeklinde kullanılırlar.
// Böylece durumu her yerde elle yazıp yazım hatası yapmıyoruz.
public class KargoDurumu {

    public static final String KABUL_EDILDI = "Kabul edildi";
    public static final String TRANSFER_MERKEZINDE = "Transfer merkezinde";
    public static final String DAGITIMDA = "Dağıtıma çıktı";
    public static final String TESLIM_EDILDI = "Teslim edildi";
    public static final String IADE_EDILDI = "İade edildi";
}
