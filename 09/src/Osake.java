public class Osake {
    private String nimi;
    public java.util.ArrayList<OsakeOsto> ostot;

    public Osake(String nimi) {
        this.nimi = nimi;
        this.ostot = new java.util.ArrayList<>();
    }

    public String getNimi() {
        return nimi;
    }

    public void setNimi(String nimi) {
        this.nimi = nimi;
    }

    public void lisaaOsto(OsakeOsto osto) {
        ostot.add(osto);
    }

    public double palautaSijoitettuPaaoma() {
        double sijoitettuPaaoma = 0;
        for (OsakeOsto osto : ostot) {
            sijoitettuPaaoma += osto.palautaSijoitettuPaaoma();
        }
        return sijoitettuPaaoma;
    }

    public double palautaArvo(double pros, int vuodet) {
        double arvo = 0;
        for (OsakeOsto osto : ostot) {
            arvo += osto.palautaSijoitettuPaaoma() + osto.palautaTuotto(pros, vuodet);
        }
        return arvo;
    }

    public double palautaArvo(double kurssi) {
        double arvo = 0;
        for (OsakeOsto osto : ostot) {
            arvo += osto.getKappalemaara() * kurssi;
        }
        return arvo;
    }

    public void tulostaOsakeTiedotJaOstot() {
        System.out.println("Osake: " + nimi);
        for (OsakeOsto osto : ostot) {
            System.out.println("\t" + osto);
        }
    }
}
