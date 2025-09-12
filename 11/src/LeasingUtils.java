import javax.swing.text.DateFormatter;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LeasingUtils {
    public static LeasingTieto kopioiTiedot(LeasingTieto alkuperainen) {
        // Copy Tietokone except sarjanumero
        Tietokone alkuperainenTietokone = alkuperainen.getTietokone();
        Tietokone uusiTietokone = new Tietokone(
                alkuperainenTietokone.getMerkki(),
                alkuperainenTietokone.getMalli(),
                "" // sarjanumero will be set later
        );
        // New Kayttaja with name "?" and osoite null
        Kayttaja uusiKayttaja = new Kayttaja("?", null);
        // Copy paivamaara
        LocalDate uusiPaivamaara = alkuperainen.getPaivamaara();
        return new LeasingTieto(uusiTietokone, uusiKayttaja, uusiPaivamaara);
    }

    public static LeasingTieto kopioiTiedot(String rivi) {
        String[] osat = rivi.split(",");
        if (osat.length < 8) {
            throw new IllegalArgumentException("Rivillä on liian vähän osia: " + rivi);
        }
        String merkki = osat[0];
        String malli = osat[1];
        String sarjanumero = osat[2];
        Tietokone tietokone = new Tietokone(merkki, malli, sarjanumero);

        String nimi = osat[3];
        String lahiosoite = osat[4];
        String postinumero = osat[5];
        String postitoimipaikka = osat[6];
        Osoite osoite = new Osoite(lahiosoite, postinumero, postitoimipaikka);
        Kayttaja kayttaja = new Kayttaja(nimi, osoite);

        String paivamaaraStr = osat[7];
        LocalDate paivamaara = LocalDate.parse(paivamaaraStr);

        return new LeasingTieto(tietokone, kayttaja, paivamaara);
    }

}
