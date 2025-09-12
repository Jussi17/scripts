public class Auto {
    private String rekisterinumero;
    private String merkki;
    private String malli;
    private int vuosimalli;

    public Auto() {
        this.rekisterinumero = null;
        this.merkki = null;
        this.malli = null;
        this.vuosimalli = 0;
    }

    public Auto(String rekisterinumero) {
        setRekisterinumero(rekisterinumero);
        this.merkki = null;
        this.malli = null;
        this.vuosimalli = 0;
    }

    public Auto(String rekisterinumero, String merkki, String malli, int vuosimalli) {
        setRekisterinumero(rekisterinumero);
        this.merkki = merkki;
        this.malli = malli;
        setVuosimalli(vuosimalli);
    }

    public String getRekisterinumero() {
        return rekisterinumero;
    }

    public void setRekisterinumero(String rekisterinumero) {
        if (rekisterinumero.length() <= 7 && rekisterinumero.contains("-")) {
            this.rekisterinumero = rekisterinumero;
        } else {
            this.rekisterinumero = "unknown";
        }
    }

    public String getMerkki() {
        return merkki;
    }

    public void setMerkki(String merkki) {
        this.merkki = merkki;
    }

    public String getMalli() {
        return malli;
    }

    public void setMalli(String malli) {
        this.malli = malli;
    }

    public int getVuosimalli() {
        return vuosimalli;
    }

    public void setVuosimalli(int vuosimalli) {
        int currentYear = java.util.Calendar.getInstance().get(java.util.Calendar.YEAR);
        if (vuosimalli >= 1900 && vuosimalli <= currentYear) {
            this.vuosimalli = vuosimalli;
        } else {
            this.vuosimalli = 2000;
        }
    }

    public void kysyTiedot() {
        java.util.Scanner scanner = new java.util.Scanner(System.in);

        System.out.print("Anna rekisterinumero: ");
        String rekisterinumeroInput = scanner.nextLine();
        setRekisterinumero(rekisterinumeroInput);

        System.out.print("Anna merkki: ");
        this.merkki = scanner.nextLine();

        System.out.print("Anna malli: ");
        this.malli = scanner.nextLine();

        System.out.print("Anna vuosimalli: ");
        int vuosimalliInput = scanner.nextInt();
        setVuosimalli(vuosimalliInput);
    }

    @Override
    public String toString() {
        return rekisterinumero + "," + merkki + "," + malli + "," + vuosimalli;
    }
}
