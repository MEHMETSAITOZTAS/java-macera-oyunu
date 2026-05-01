// EŞYA (SOYUT SINIF)
abstract class Esya {
    String id;
    String ad;
    String aciklama;

    Esya(String id, String ad, String aciklama) {
        this.id = id;
        this.ad = ad;
        this.aciklama = aciklama;
    }

    abstract void kullan(Oyuncu oyuncu, OyunMotoru motor);
}