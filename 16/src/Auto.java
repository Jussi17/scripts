public class Auto extends Ajoneuvo{
    private int henkilolkm;
    private String vaihteisto;

    public Auto() {
        super();
        this.henkilolkm = 0;
        this.vaihteisto = "Tuntematon";
    }
    public Auto(String nimi, int maksiminopeus, int paino, int henkilolkm, String vaihteisto) {
        super(nimi, maksiminopeus, paino);
        this.henkilolkm = Math.max(henkilolkm, 0);
        this.vaihteisto = vaihteisto;
    }
    public int getHenkilolkm() {
        return henkilolkm;
    }
    public void setHenkilolkm(int henkilolkm) {
        this.henkilolkm = Math.max(henkilolkm, 0);
    }
    public String getVaihteisto() {
        return vaihteisto;
    }
    public void setVaihteisto(String vaihteisto) {
        if (vaihteisto.equalsIgnoreCase("manuaali") || vaihteisto.equalsIgnoreCase("automaatti")) {
            this.vaihteisto = vaihteisto;
        } else {
            this.vaihteisto = "Tuntematon";
        }
    }
    @Override
    public String toString() {
        return String.format("%s, %d, %s", super.toString(), henkilolkm, vaihteisto);
    }
}
