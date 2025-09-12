import java.time.LocalDate;

public class Opiskelija extends Henkilo {
    private int opiskelijanumero;
    private LocalDate aloituspaiva;

    public Opiskelija(String nimi, String osoite, LocalDate syntymaPaiva, int opiskelijanumero, LocalDate aloituspaiva) {
        super(nimi, osoite, syntymaPaiva);
        this.opiskelijanumero = opiskelijanumero;
        this.aloituspaiva = aloituspaiva;
    }

    public void tulostaOpiskelija() {
        System.out.println(getHenkilonTiedot() + ", " + opiskelijanumero + ", " + aloituspaiva);
    }

    public int getOpiskelijanumero() {
        return opiskelijanumero;
    }

    public void setOpiskelijanumero(int opiskelijanumero) {
        this.opiskelijanumero = opiskelijanumero;
    }

    public LocalDate getAloituspaiva() {
        return aloituspaiva;
    }

    public void setAloituspaiva(LocalDate aloituspaiva) {
        this.aloituspaiva = aloituspaiva;
    }

    @Override
    public String toString() {
        return getNimi() + ", " + getOsoite() + ", " + getSyntymaPaiva()
                + ", " + opiskelijanumero + ", " + aloituspaiva;
    }
}