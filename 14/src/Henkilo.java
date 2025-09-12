import java.time.LocalDate;

public class Henkilo {
    private String nimi;
    private String osoite;
    private LocalDate syntymaPaiva;

    public Henkilo(String nimi, String osoite, LocalDate syntymaPaiva) {
        this.nimi = nimi;
        this.osoite = osoite;
        this.syntymaPaiva = syntymaPaiva;
    }

    protected String getHenkilonTiedot() {
        return nimi + ", " + osoite + ", " + syntymaPaiva;
    }

    public String getNimi() {
        return nimi;
    }

    public void setNimi(String nimi) {
        this.nimi = nimi;
    }

    public String getOsoite() {
        return osoite;
    }

    public void setOsoite(String osoite) {
        this.osoite = osoite;
    }

    public LocalDate getSyntymaPaiva() {
        return syntymaPaiva;
    }

    public void setSyntymaPaiva(LocalDate syntymaPaiva) {
        this.syntymaPaiva = syntymaPaiva;
    }

    @Override
    public String toString() {
        return "Henkilo{" + "nimi='" + nimi + '\'' + ", osoite='" + osoite + '\'' + ", syntymaPaiva=" + syntymaPaiva + '}';
    }
}

