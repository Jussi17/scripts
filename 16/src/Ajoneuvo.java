public class Ajoneuvo {
    private String nimi;
    private int maksiminopeus;
    private int paino;

    public Ajoneuvo() {
        this.nimi = "Tuntematon";
        this.maksiminopeus = 0;
        this.paino = 0;
    }

    public Ajoneuvo(String nimi, int maksiminopeus, int paino) {
        this.nimi = nimi;
        this.maksiminopeus = Math.max(maksiminopeus, 0);
        this.paino = Math.max(paino, 0);
    }

    public String getNimi() {
        return nimi;
    }
    public void setNimi(String nimi) {
        this.nimi = nimi;
    }
    public int getMaksiminopeus() {
        return maksiminopeus;
    }
    public void setMaksiminopeus(int maksiminopeus) {
        this.maksiminopeus = Math.max(maksiminopeus, 0);
    }
    public int getPaino() {
        return paino;
    }
    public void setPaino(int paino) {
        this.paino = Math.max(paino, 0);
    }
    @Override
    public String toString() {
        return String.format("%s, %d, %d", nimi, maksiminopeus, paino);
    }
}
