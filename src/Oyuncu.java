import java.util.*;

// OYUNCU SINIFI
class Oyuncu {
    Oda suankiOda;
    List<Esya> envanter = new ArrayList<>();
    int can = 100;

    void git(String yon) {
        Oda sonraki = suankiOda.cikisGetir(yon);
        if (sonraki == null) {
            System.out.println("O yöne gidemezsin!");
            return;
        }
        suankiOda = sonraki;
        sonraki.tanimla();
    }

    void al(String esyaId) {
        for (int i = 0; i < suankiOda.esyalar.size(); i++) {
            Esya e = suankiOda.esyalar.get(i);
            if (e.id.equals(esyaId)) {
                envanter.add(e);
                suankiOda.esyalar.remove(i);
                System.out.println(e.ad + " çantana eklendi.");
                return;
            }
        }
        System.out.println("Böyle bir eşya burada yok.");
    }

    void kullan(String esyaId, OyunMotoru motor) {
        for (Esya e : envanter) {
            if (e.id.equals(esyaId)) {
                e.kullan(this, motor);
                return;
            }
        }
        System.out.println("Çantanda böyle bir eşya yok.");
    }

    void envanterGoster() {
        System.out.println("--- Çantan ---");
        if (envanter.isEmpty()) System.out.println("Boş");
        else envanter.forEach(e -> System.out.println(e.id + " - " + e.ad));
    }
}