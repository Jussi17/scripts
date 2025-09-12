public class Osoite {
    private String lahiosoite;
    private String postinumero;
    private String postitoimipaikka;

    public Osoite() {
        this.lahiosoite = null;
        this.postinumero = null;
        this.postitoimipaikka = null;
    }

    public Osoite(String lahiosoite, String postinumero, String postitoimipaikka) {
        this.lahiosoite = lahiosoite;
        this.postinumero = postinumero;
        this.postitoimipaikka = postitoimipaikka;
    }

    public String getLahiosoite() {
        return lahiosoite;
    }

    public String getPostinumero() {
        return postinumero;
    }

    public String getPostitoimipaikka() {
        return postitoimipaikka;
    }

    public void setLahiosoite(String lahiosoite) {
        this.lahiosoite = lahiosoite;
    }

    public void setPostinumero(String postinumero) {
        if (postinumero != null && postinumero.length() == 5 && postinumero.chars().allMatch(Character::isDigit)) {
            this.postinumero = postinumero;
        } else {
            this.postinumero = "00000";
        }
    }


    public void setPostitoimipaikka(String postitoimipaikka) {
        this.postitoimipaikka = postitoimipaikka;
    }

    @Override
    public String toString() {
        return lahiosoite + "," + postinumero + "," + postitoimipaikka;
    }
}

