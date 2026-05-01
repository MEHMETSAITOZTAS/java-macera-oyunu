// İKSİR EŞYASI
class Iksir extends Esya {
    int iyilesmeMiktari;

    Iksir(String id, String ad, String aciklama, int iyilesmeMiktari) {
        super(id, ad, aciklama);
        this.iyilesmeMiktari = iyilesmeMiktari;
    }

    @Override
    void kullan(Oyuncu oyuncu, OyunMotoru motor) {
        oyuncu.can += iyilesmeMiktari;
        System.out.println(ad + " içildi. +" + iyilesmeMiktari + " Can. Güncel Can: " + oyuncu.can);
    }
}