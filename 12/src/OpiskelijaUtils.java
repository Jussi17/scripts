public class OpiskelijaUtils {
    public static Opiskelija tarkastaTiedot(Opiskelija opiskelija) {
        if (opiskelija.getEtunimi() == null || opiskelija.getEtunimi().isEmpty() ||
            opiskelija.getSukunimi() == null || opiskelija.getSukunimi().isEmpty() ||
            opiskelija.getOpiskelijanumero() == null || opiskelija.getOpiskelijanumero().isEmpty() ||
            opiskelija.getOsoite() == null ||
            opiskelija.getOsoite().getLahiosoite() == null || opiskelija.getOsoite().getLahiosoite().isEmpty() ||
            opiskelija.getOsoite().getPostinumero() == null || opiskelija.getOsoite().getPostinumero().isEmpty() ||
            opiskelija.getOsoite().getPostitoimipaikka() == null || opiskelija.getOsoite().getPostitoimipaikka().isEmpty()) {
            return null;
        }

        String etunimi = opiskelija.getEtunimi();
        String sukunimi = opiskelija.getSukunimi();
        if (!etunimi.isEmpty()) {
            etunimi = etunimi.substring(0, 1).toUpperCase() + etunimi.substring(1).toLowerCase();
            opiskelija.setEtunimi(etunimi);
        }
        if (!sukunimi.isEmpty()) {
            sukunimi = sukunimi.substring(0, 1).toUpperCase() + sukunimi.substring(1).toLowerCase();
            opiskelija.setSukunimi(sukunimi);
        }

        String opiskelijanumero = opiskelija.getOpiskelijanumero();
        if (!opiskelijanumero.matches("\\d+")) {
            return null;
        }

        return opiskelija;
    }
}
