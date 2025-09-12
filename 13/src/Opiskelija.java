import java.time.LocalDate;

public class Opiskelija {
    private int opiskelijanumero;
    private LocalDate aloituspaiva;
    private Henkilo henkilo;

    public Opiskelija(String nimi, String osoite, LocalDate syntymaPaiva, int opiskelijanumero, LocalDate aloituspaiva) {
        this.henkilo = new Henkilo(nimi, osoite, syntymaPaiva);
        this.opiskelijanumero = opiskelijanumero;
        this.aloituspaiva = aloituspaiva;
    }

    public void tulostaOpiskelija() {
        System.out.println(henkilo.getHenkilonTiedot() + ", " + opiskelijanumero + ", " + aloituspaiva);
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
        return henkilo.getNimi() + ", " + henkilo.getOsoite() + ", " + henkilo.getSyntymaPaiva()
                + ", " + opiskelijanumero + ", " + aloituspaiva;
    }
}
