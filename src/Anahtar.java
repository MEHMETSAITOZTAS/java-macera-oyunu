// ANAHTAR EŞYASI
class Anahtar extends Esya {
    String acilanYon;

    Anahtar(String id, String ad, String aciklama, String acilanYon) {
        super(id, ad, aciklama);
        this.acilanYon = acilanYon;
    }

    @Override
    void kullan(Oyuncu oyuncu, OyunMotoru motor) {
        Oda suankiOda = oyuncu.suankiOda;
        Oda hedefOda = suankiOda.cikisGetir(acilanYon);

        if (hedefOda == null) {
            System.out.println("Bu anahtar burada bir işe yaramıyor.");
            return;
        }

        System.out.println("Anahtarı kullandın! " + acilanYon + " yönündeki kapı açıldı.");
        oyuncu.suankiOda = hedefOda;
        hedefOda.tanimla();
    }
}