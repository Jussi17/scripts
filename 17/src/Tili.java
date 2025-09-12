public abstract class Tili {
    private String tilinumero;
    private String omistaja;
    private double saldoEuroa;
    private double vuosikorko;

    public Tili() {
        this("Unknown", "Unknown", 0, 0);
    }

    public Tili(String tilinumero, String omistaja) {
        this(tilinumero, omistaja, 0, 0);
    }

    public Tili(String tilinumero, String omistaja, double saldoEuroa, double vuosikorko) {
        setTilinumero(tilinumero);
        setOmistaja(omistaja);
        setSaldoEuroa(saldoEuroa);
        setVuosikorko(vuosikorko);
    }

    public String getTilinumero() {
        return tilinumero;
    }

    public void setTilinumero(String tilinumero) {
        if (tilinumero != null && tilinumero.length() >= 15 && tilinumero.length() <= 34) {
            this.tilinumero = tilinumero;
        } else {
            this.tilinumero = "Unknown";
        }
    }

    public String getOmistaja() {
        return omistaja;
    }

    public void setOmistaja(String omistaja) {
        this.omistaja = (omistaja != null ? omistaja : "Unknown");
    }

    public double getSaldoEuroa() {
        return saldoEuroa;
    }

    public void setSaldoEuroa(double saldoEuroa) {
        this.saldoEuroa = Math.max(saldoEuroa, 0);
    }

    public double getVuosikorko() {
        return vuosikorko;
    }

    public void setVuosikorko(double vuosikorko) {
        this.vuosikorko = Math.max(vuosikorko, 0);
    }

    public abstract double laskeVuosiKorkotuotto();

    public abstract void tulostaTilinTiedot();
}
