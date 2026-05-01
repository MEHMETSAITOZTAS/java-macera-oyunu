import java.util.*;

// ODA SINIFI
class Oda {
    String id, ad, aciklama;
    Map<String, Oda> cikislar = new HashMap<>();
    List<Esya> esyalar = new ArrayList<>();
    List<Karakter> karakterler = new ArrayList<>();

    Oda(String id, String ad, String aciklama) {
        this.id = id;
        this.ad = ad;
        this.aciklama = aciklama;
    }

    void bagla(String yon, Oda hedef) { cikislar.put(yon, hedef); }
    Oda cikisGetir(String yon) { return cikislar.get(yon); }

    void tanimla() {
        System.out.println("\n=== " + ad + " ===");
        System.out.println(aciklama);
        System.out.print("Çıkışlar: ");
        cikislar.keySet().forEach(yon -> System.out.print(yon + " "));
        System.out.println();

        if(!esyalar.isEmpty()) {
            System.out.print("Yerdeki Eşyalar: ");
            esyalar.forEach(e -> System.out.print(e.id + " "));
            System.out.println();
        }
    }
}