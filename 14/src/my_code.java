/*

Toteuta ohjelma, joka hyödyntää aiemmassa tehtävässä rakentamaasi luokkarakennetta (luokat Henkilo, Opiskelija, ja Henkilokunta).
Ohjelman tulee mahdollistaa uusien henkilöiden tietojen syöttö ja tallennus sekä tietojen erittely ja tulostus opiskelijoiden ja henkilökunnan mukaan.

Ohjelman vaatimukset:

Ohjelma kysyy käyttäjältä, haluaako hän syöttää uuden henkilön tiedot.

Jos vastaus on "k" (kyllä), ohjelma jatkaa tietojen kysymistä.
Jos vastaus on "e" (ei), ohjelma siirtyy tietojen tulostukseen.
Ohjelma kysyy syötettävän henkilön tyypin:

Onko henkilö opiskelija vai henkilökunnan jäsen?
Tietojen syöttö:

Ohjelma pyytää valitun tyypin mukaiset tiedot:
Opiskelijan tiedot sisältävät nimen, osoitteen, syntymäajan, opiskelijanumeron ja aloituspäivän.
Henkilökunnan jäsenen tiedot sisältävät nimen, osoitteen, syntymäajan, työntekijänumeron, toimipaikan ja tittelin.
Syötetyt henkilöt (sekä opiskelijat että henkilökunnan jäsenet) tallennetaan yhteiseen henkilot-nimiseen listaan.
Tulostus:

Kun käyttäjä ei halua enää syöttää uusia tietoja, ohjelma tulostaa kaikki listassa olevat henkilöt.
Käytä instanceof-operaattoria tunnistaaksesi, onko kyseessä Opiskelija vai Henkilokunta.
Tulosta tiedot niin, että ensin listataan kaikki opiskelijat ja sen jälkeen kaikki henkilökunnan jäsenet.
Vinkki: Voit hyödyntää instanceof-operaattoria luokan tunnistamisessa seuraavasti:

java
Kopioi koodi
for (Object o : henkilot) {
    if (o instanceof Opiskelija) {
        Opiskelija op = (Opiskelija) o;
        System.out.println(op.getNimi());
        // TODO: Tulosta muut opiskelijan tiedot
    }
}

// TODO: Tunnista ja tulosta henkilökunnan tiedot seuraavaksi.
Ohjeita:

Käytä ArrayList-listaa tallentamaan kaikki henkilöt.
Toteuta kaikki tulostukset selkeinä ja helppolukuisina.
Pidä huoli, että ohjelma toimii myös silloin, kun syötetään vain opiskelijoita tai vain henkilökunnan jäseniä.

Ohessa mallituloste ohjelmasta:

    Haluatko syöttää uuden henkilön tiedot? (k/e): k
    Onko henkilö opiskelija vai henkilökuntaa? (o/h): o
    Syötä nimi: Jukka Kinnunen
    Syötä osoite: Havupolku 13 89100 Kuopio
    Syötä syntymäaika (pp.kk.vvvv): 12.01.2022
    Syötä opiskelijanumero: 12
    Syötä aloituspäivä (pp.kk.vvvv): 01.01.2024
    Haluatko syöttää uuden henkilön tiedot? (k/e): k
    Onko henkilö opiskelija vai henkilökuntaa? (o/h): h
    Syötä nimi: Sami Lahti
    Syötä osoite: Peurakuja 3
    Syötä syntymäaika (pp.kk.vvvv): 01.03.1990
    Syötä työntekijänumero: 34
    Syötä toimipaikka: Kuopio Campus
    Syötä titteli: Lehtori
    Haluatko syöttää uuden henkilön tiedot? (k/e): e

    Opiskelijat:
    Jukka Kinnunen, Havupolku 13 89100 Kuopio, 2022-01-12, 12, 2024-01-01

    Henkilökunnan jäsenet:
    Sami Lahti, Peurakuja 3, 1990-03-01, 34, Kuopio Campus, Lehtori

*/


import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class my_code {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Object> henkilot = new ArrayList<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");

        while (true) {
            System.out.print("Haluatko syöttää uuden henkilön tiedot? (k/e): ");
            String vastaus = scanner.nextLine().trim().toLowerCase();
            if (vastaus.equals("e")) {
                break;
            } else if (!vastaus.equals("k")) {
                System.out.println("Virheellinen syöte. Yritä uudelleen.");
                continue;
            }

            System.out.print("Onko henkilö opiskelija vai henkilökuntaa? (o/h): ");
            String tyyppi = scanner.nextLine().trim().toLowerCase();
            if (!tyyppi.equals("o") && !tyyppi.equals("h")) {
                System.out.println("Virheellinen syöte. Yritä uudelleen.");
                continue;
            }

            System.out.print("Syötä nimi: ");
            String nimi = scanner.nextLine().trim();
            System.out.print("Syötä osoite: ");
            String osoite = scanner.nextLine().trim();
            System.out.print("Syötä syntymäaika (pp.kk.vvvv): ");
            LocalDate syntymaPaiva;
            try {
                syntymaPaiva = LocalDate.parse(scanner.nextLine().trim(), formatter);
            } catch (Exception e) {
                System.out.println("Virheellinen päivämäärä. Yritä uudelleen.");
                continue;
            }

            if (tyyppi.equals("o")) {
                System.out.print("Syötä opiskelijanumero: ");
                int opiskelijanumero;
                try {
                    opiskelijanumero = Integer.parseInt(scanner.nextLine().trim());
                } catch (NumberFormatException e) {
                    System.out.println("Virheellinen opiskelijanumero. Yritä uudelleen.");
                    continue;
                }
                System.out.print("Syötä aloituspäivä (pp.kk.vvvv): ");
                LocalDate aloituspaiva;
                try {
                    aloituspaiva = LocalDate.parse(scanner.nextLine().trim(), formatter);
                } catch (Exception e) {
                    System.out.println("Virheellinen päivämäärä. Yritä uudelleen.");
                    continue;
                }

                henkilot.add(new Opiskelija(nimi, osoite, syntymaPaiva, opiskelijanumero, aloituspaiva));

            } else {
                System.out.print("Syötä työntekijänumero: ");
                String tyontekijanumero = scanner.nextLine().trim();
                System.out.print("Syötä toimipaikka: ");
                String toimipaikka = scanner.nextLine().trim();
                System.out.print("Syötä titteli: ");
                String titteli = scanner.nextLine().trim();

                henkilot.add(new Henkilokunta(nimi, osoite, syntymaPaiva, tyontekijanumero, toimipaikka, titteli));
            }
        }

        System.out.println("\nOpiskelijat:");
        for (Object o : henkilot) {
            if (o instanceof Opiskelija) {
                Opiskelija op = (Opiskelija) o;
                System.out.println(op);
            }
        }

        System.out.println("\nHenkilökunnan jäsenet:");
        for (Object o : henkilot) {
            if (o instanceof Henkilokunta) {
                Henkilokunta h = (Henkilokunta) o;
                System.out.println(h);
            }
        }

        scanner.close();
    }
}

