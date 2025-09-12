public class Henkilokunta {
    private Henkilo henkilo;
    private String tyontekijanumero;
    private String toimipaikka;
    private String titteli;

    public Henkilokunta(String nimi, String osoite, java.time.LocalDate syntymaPaiva, String tyontekijanumero, String toimipaikka, String titteli) {
        this.henkilo = new Henkilo(nimi, osoite, syntymaPaiva);
        this.tyontekijanumero = tyontekijanumero;
        this.toimipaikka = toimipaikka;
        this.titteli = titteli;
    }
    public void tulostaHenkilokunta() {
        System.out.println(henkilo.getHenkilonTiedot() + ", " + tyontekijanumero + ", " + toimipaikka + ", " + titteli);
    }
    public String getTyontekijanumero() {
        return tyontekijanumero;
    }
    public void setTyontekijanumero(String tyontekijanumero) {
        this.tyontekijanumero = tyontekijanumero;
    }
    public String getToimipaikka() {
        return toimipaikka;
    }
    public void setToimipaikka(String toimipaikka) {
        this.toimipaikka = toimipaikka;
    }
    public String getTitteli() {
        return titteli;
    }
    public void setTitteli(String titteli) {
        this.titteli = titteli;
    }
    @Override
    public String toString() {
        return henkilo.getNimi() + ", " + henkilo.getOsoite() + ", " + henkilo.getSyntymaPaiva()
                + ", " + tyontekijanumero + ", " + toimipaikka + ", " + titteli;
    }
}
