import java.util.*;

// OYUN MOTORU SINIFI
class OyunMotoru {
    Oyuncu oyuncu = new Oyuncu();
    Scanner tarayici = new Scanner(System.in);

    void baslat() {
        Oda salon = new Oda("salon", "Giriş Salonu", "Eski ve tozlu bir salon.");
        Oda mutfak = new Oda("mutfak", "Mutfak", "Yemek kokuları gelen bir mutfak.");

        salon.bagla("kuzey", mutfak);
        mutfak.bagla("guney", salon);

        salon.esyalar.add(new Anahtar("anahtar", "Gümüş Anahtar", "Mutfağı açar.", "kuzey"));

        oyuncu.suankiOda = salon;

        System.out.println("=== Macera Başlıyor ===");
        oyuncu.suankiOda.tanimla();

        while (true) {
            System.out.print("\nNe yapacaksın? > ");
            komutIsle(tarayici.nextLine());
        }
    }

    void komutIsle(String girdi) {
        String[] parcalar = girdi.toLowerCase().split(" ");
        if (parcalar.length == 0) return;
        String komut = parcalar[0];

        switch (komut) {
            case "git" -> { if(parcalar.length > 1) oyuncu.git(parcalar[1]); }
            case "al" -> { if(parcalar.length > 1) oyuncu.al(parcalar[1]); }
            case "kullan" -> { if(parcalar.length > 1) oyuncu.kullan(parcalar[1], this); }
            case "canta" -> oyuncu.envanterGoster();
            case "bak" -> oyuncu.suankiOda.tanimla();
            case "cik" -> System.exit(0);
            default -> System.out.println("Komutlar: git [yön], al [eşya], kullan [eşya], canta, bak, cik");
        }
    }
}