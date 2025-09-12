
/*
Seuraavassa tehtävässä harjoitellaan edelleen kääreluokkia ja myös olioiden välittämistä parametreina

Tee siis seuraava ohjelma, joka luo olioita jo olemassa olevien olioiden tiedoista

Ohjelmassa käsitellään Leasing-tietokoneita. Ongelmana on, että tietokoneet ovat mallitiedoiltaan samoja,
mutta vain sarjanumero ja käyttäjän tiedot eroavat.
Et halua kirjoittaa koneen perustietoja aina ja aina uudelleen, joten päätät tehdä avustavan ohjelman.

Tee luokat:

Tietokone, jolla on yksityiset attribuutit:
- Merkki (String)
- Malli (String)
- Sarjanumero (String)
Luonnollisesti teet luokalle getterit ja setterit. Mitään eritystarkistuksia ei settereissä tarvitse tehdä
Tee oletumuodostin ja muodostin, jossa voit antaa kaikki arvot luokan attribuutteihin
Tee toString-metodi aiemmin kuvatulla tavalla eli palauttaa tiedot merkkijonona, pilkulla erotettuina.


Kayttaja, jolla on yksityiset attribuutit:

- Nimi (String)
- Osoite (Olio), käytä tässä Osoite-luokkaa periasatteella, jota käytit aiemmin edellisen teeman yhteydessä
Luonnollisesti teet luokalle getterit ja setterit. Mitään eritystarkistuksia ei settereissä tarvitse tehdä
Tee oletumuodostin ja muodostin, jossa voit antaa kaikki arvot luokan attribuutteihin
Tee toString-metodi aiemmin kuvatulla tavalla eli palauttaa tiedot merkkijonona pilkulla erotettuina.


LeasingTieto, jolla on yksityiset attribuutit:
- Tietokone (olio)
- Kayttaja (olio)
- Paivamaara (LocalDate)
Luonnollisesti teet luokalle getterit ja setterit. Mitään eritystarkistuksia ei settereissä tarvitse tehdä
Tee oletusmuodostin ja muodostin, jossa voit antaa kaikki arvot luokan attribuutteihin.
Tee toString-metodi aiemmin kuvatulla tavalla eli palauttaa tiedot merkkijonona pilkulla erotettuina.

LeasingUtils, jolla on static metodi LeasingTieto kopioiTiedot(LeasingTieto)
- Parametrina LeasingTieto- olio
- Luo uuden LeasingTieto-olion
- Kopioi parametrina tulevasta LeasingTiedossa olevan Tietokone-olion tiedot lukuunottamatta sarjanumeroa uuteen LeasingTieto-olion Tietokone-olioon
- Uuden LeasingTiedon Kayttaja-olion käyttäjänimeksi tulee '?' ja osoitteeksi null. Tietoja ei kopioida parametrina tulevalta LeasingTieto-oliolta
- Palauttaa uuden LeasingTieto-olion.


Tee pääohjelma, joka kysyy seuraavat tiedot:
- nimi
- lähiosoite
- postinumero,
- postitoimipaikka
- merkki
- malli
- sarjanumero
- päivämäärä

- Luo seuraavat oliot
    - osoite
    - käyttäjä
    - tietokone
- Luo LeasingTieto-olion käyttäen edellä luotuja olioita ja annettua päivämäärää

- Kysyy myös ”Lisätäänkö uusi tieto (k/e)?”. Jos tieto lisätään, käytetään LeasingUtilsin KopioiTiedot -metodia, joka palauttaa uuden LeasingTieto-olion
- Kysytään käyttäjältä nyt vain tietokoneen sarjanumero, käyttäjän tiedot sekä päivämäärä.
- Lopuksi  tulostetaan ekan LeasingTiedot-olion tiedot ja sitten kopioimalla luodun toisen olion.

Ohessa mallituloste ohjelmasta:

Anna käyttäjän nimi: Jussi Juonio
Anna käyttäjän lähiosoite: Kauppakatu 12
Anna käyttäjän postinumero: 78100
Anna käyttäjän postitoimipaikka: Kuopio
Anna tietokoneen merkki: Asus
Anna tietokoneen malli: x90
Anna tietokoneen sarjanumero: 12312-234x
Anna päivämäärä ja aika (dd.mm.yyyy): 01.01.2024
Lisätäänkö uusi leasing kone (kopioidaan tiedot)? k
Anna uuden tietokoneen sarjanumero: 12312-77834-9
Anna uuden  käyttäjän nimi: Matti Mainio
Anna uusi päivämäärä ja aika (dd.mm.yyyy): 12.02.2024
Ekan koneen tiedot
Asus,x90,12312-234x,Jussi Juonio, Kauppakatu 12,78100,Kuopio,2024-01-01
Tokan koneen tiedot
Asus,x90,12312-77834-9,Matti Mainio, null,2024-02-12


*/


import javax.swing.text.DateFormatter;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class my_code {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");

        System.out.print("Anna käyttäjän nimi: ");
        String nimi = scanner.nextLine();

        System.out.print("Anna käyttäjän lähiosoite: ");
        String lahiosoite = scanner.nextLine();

        System.out.print("Anna käyttäjän postinumero: ");
        String postinumero = scanner.nextLine();

        System.out.print("Anna käyttäjän postitoimipaikka: ");
        String postitoimipaikka = scanner.nextLine();

        System.out.print("Anna tietokoneen merkki: ");
        String merkki = scanner.nextLine();

        System.out.print("Anna tietokoneen malli: ");
        String malli = scanner.nextLine();

        System.out.print("Anna tietokoneen sarjanumero: ");
        String sarjanumero = scanner.nextLine();

        System.out.print("Anna päivämäärä ja aika (dd.mm.yyyy): ");
        String paivamaaraStr = scanner.nextLine();
        LocalDate paivamaara = LocalDate.parse(paivamaaraStr, formatter);

        Osoite osoite = new Osoite(lahiosoite, postinumero, postitoimipaikka);
        Kayttaja kayttaja = new Kayttaja(nimi, osoite);
        Tietokone tietokone = new Tietokone(merkki, malli, sarjanumero);
        LeasingTieto leasingTieto1 = new LeasingTieto(tietokone, kayttaja, paivamaara);

        LeasingTieto leasingTieto2 = null;

        System.out.print("Lisätäänkö uusi leasing kone (kopioidaan tiedot)? (k/e): ");
        String vastaus = scanner.nextLine();

        if (vastaus.equalsIgnoreCase("k")) {
            System.out.print("Anna uuden tietokoneen sarjanumero: ");
            String uusiSarjanumero = scanner.nextLine();
            System.out.print("Anna uuden käyttäjän nimi: ");
            String uusiNimi = scanner.nextLine();
            System.out.print("Anna uusi päivämäärä ja aika (dd.mm.yyyy): ");
            String uusiPaivamaaraStr = scanner.nextLine();
            LocalDate uusiPaivamaara = LocalDate.parse(uusiPaivamaaraStr, formatter);

            leasingTieto2 = LeasingUtils.kopioiTiedot(leasingTieto1);
            leasingTieto2.getTietokone().setSarjanumero(uusiSarjanumero);
            leasingTieto2.getKayttaja().setNimi(uusiNimi);
            leasingTieto2.setPaivamaara(uusiPaivamaara);
        }

        System.out.println("Ekan koneen tiedot");
        System.out.println(leasingTieto1.toString());

        if (leasingTieto2 != null) {
            System.out.println("Tokan koneen tiedot");
            System.out.println(leasingTieto2.toString());
        }

        scanner.close();
    }
}

