public class Vene extends Ajoneuvo{
    private int kantavuus;
    private int syvays;

    public Vene() {
        super();
        this.kantavuus = 0;
        this.syvays = 0;
    }
    public Vene(String nimi, int maksiminopeus, int paino, int kantavuus, int syvays) {
        super(nimi, maksiminopeus, paino);
        this.kantavuus = Math.max(kantavuus, 0);
        this.syvays = Math.max(syvays, 0);
    }
    public int getKantavuus() {
        return kantavuus;
    }
    public void setKantavuus(int kantavuus) {
        this.kantavuus = Math.max(kantavuus, 0);
    }
    public int getSyvays() {
        return syvays;
    }
    public void setSyvays(int syvays) {
        this.syvays = Math.max(syvays, 0);
    }
    @Override
    public String toString() {
        return String.format("%s, %d, %d", super.toString(), kantavuus, syvays);
    }
}