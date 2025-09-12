
import java.util.Scanner;

/*
Tee ohjelma, joka kysyy käyttäjältä suorakaiteen korkeuden, leveyden,
piirtomerkin ja sen, tulostetaanko se täytettynä vai ei.
Huomioi, että tiedot kysytään juuri edellämainitussa järjestyksessä.
Ohjelma tulostaa sitten suorakaiteen annetulla merkillä
Huolehdi, että toimii sekä isolla koolla että eellä

Anna korkeus: 5
Anna leveys: 6
Anna piirtomerkki: *
Täytetty vai ei (k=kyllä, e=ei): k

******
******
******
******
******


Toinen ajoesimerkki
Anna korkeus: 5
Anna leveys: 6
Anna piirtomerkki: *
Täytetty vai ei (k=kyllä, e=ei): e

******
*    *
*    *
*    *
******
 */
public class my_code {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Anna korkeus: ");
        int korkeus = Integer.parseInt(input.nextLine());

        System.out.print("Anna leveys: ");
        int leveys = Integer.parseInt(input.nextLine());

        System.out.print("Anna piirtomerkki: ");
        char merkki = input.nextLine().charAt(0);

        System.out.print("Täytetty vai ei (k=kyllä, e=ei): ");
        char valinta = input.nextLine().toUpperCase().charAt(0);

        for (int i = 0; i < korkeus; i++) {
            for (int j = 0; j < leveys; j++) {
                if (valinta == 'K' || i == 0 || i == korkeus - 1 || j == 0 || j == leveys - 1) {
                    System.out.print(merkki);
                } else {
                    System.out.print(' ');
                }
            }
            System.out.println();
        }

    }
}
