

/*
Tee ohjelma joka kysyy käyttäjältä yhden osakkeen nimen (merkkijono), osinkotuottoprosentin (desimaali)
ja sijoitettava rahamäärän(kokonaisluku).
Huomioi, että nämä kysytään juuri edellämainitussa järjestyksessä.
Sitten ohjelma tulostaa alla olevaan tapaan lauseen, jossa se käyttää näitä tietoja.

Anna osake:Nordea
Anna osinkopros:3,5
Anna sijoitus:3400
Osakkeen Nordea tuotto pääomalle 3400 on 119.00
*/

import java.util.Scanner;

public class my_code {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Anna osake:");
        String osakkeenNimi = input.nextLine();

        System.out.print("Anna osinkopros:");
        double osinkoProsentti = input.nextDouble();

        System.out.print("Anna sijoitus:");
        int sijoitusMaara = input.nextInt();

        double tuotto = osinkoProsentti / 100 * sijoitusMaara;

        System.out.printf("Osakkeen %s tuotto pääomalle %d on %.2f", osakkeenNimi, sijoitusMaara, tuotto);
    }
}
