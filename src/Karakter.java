// KARAKTER (NPC)
class Karakter {
    String ad;
    String diyalog;

    Karakter(String ad, String diyalog) {
        this.ad = ad;
        this.diyalog = diyalog;
    }

    void konus() {
        System.out.println(ad + ": " + diyalog);
    }
}