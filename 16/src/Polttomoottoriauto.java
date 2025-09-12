public class Polttomoottoriauto extends Auto{
    private int tankinKoko;
    private double kulutus;

    public Polttomoottoriauto() {
        super();
        this.tankinKoko = 0;
        this.kulutus = 0.0;
    }

    public Polttomoottoriauto(String merkki, int maksiminopeus, int paino, int henkilolkm, String vaihteisto, int tankinKoko, double kulutus) {
        super(merkki, maksiminopeus, paino, henkilolkm, vaihteisto);
        this.tankinKoko = Math.max(tankinKoko, 0);
        this.kulutus = Math.max(kulutus, 0.0);
    }

    public int getMoottoritilavuus() {
        return tankinKoko;
    }

    public void setMoottoritilavuus(int tankinKoko) {
        this.tankinKoko = Math.max(tankinKoko, 0);
    }

    public double getPolttoaineenKulutus() {
        return kulutus;
    }

    public void setPolttoaineenKulutus(double kulutus) {
        this.kulutus = Math.max(kulutus, 0.0);
    }

    @Override
    public String toString() {
        return String.format("%s, %d, %.2f", super.toString(), tankinKoko, kulutus);
    }
}
