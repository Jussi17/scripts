
/*
Tee luokka Opiskelija, jolla on yksityiset attribuutit(jäsenmuuttujat):
- etunimi (merkkijono)
- sukunimi (merkkijono)
- opiskelijanumero (kokonaisluku)
- osoite(merkkijono, joka sisältää kaiken eli katuosoite, postinro,..)

Tee luokalle ns. oletusmuodostin sekä muodostin, jossa annetaan arvot kaikille luokan attribuuteille.
Tee kaikille tiedoille get- (esim getSukunimj) ja set-(esim setSukunimi) methodit, jotta tietoja pääsee muokkaamaan ja lukemaan.
Tee myös toString -metodi, joka palauttaa atribuuttien arvot pilkulla erotettuina.
Testaa pääohjelmassa seuraavasti:
- Luo Opiskelija-olio käyttäen oletusmuodostinta ja tulosta sen tiedot käyttäen toString -metodia.
- Luo Opiskelija-olio käyttäen muodostinta, jossa annetaan kakkille attribuuteille tiedot(Jussi Juonio, 123, Keskuskuja 15) ja tulosta sen tiedot käyttäen toString -metodia.
- Tulosta jälkimmäisen Opiskelija-olion attribuuttien arvot kukin omalle rivilleen. Käytä get-metodeja.
- Aseta ensimmäinen Opiskelija-olion etunimeksi "Matti", sukunimeksi "Mainio" ja osoitteeksi "Kauppakatu 12". Käytä set-metodeja.
- Tulosta lopuksi ensimmäisen Opiskelija-olion tiedot. Käytä toString -metodia.

Käytä vain ja ainostaan luokkanimeä ja attribuuttinimiä, jotka annettu tehtävänannossa!

Ohessa mallituloste ohjelmasta

null,null,0,null
Jussi,Juonio,123,Keskuskuja 15
Jussi
Juonio
123
Keskuskuja 15
Matti,Mainio,123,Kauppakatu 12

*/

import java.util.Scanner;

public class my_code {
    public static void main(String[] args) {
        Opiskelija opiskelija1 = new Opiskelija();
        System.out.println(opiskelija1.toString());

        Opiskelija opiskelija2 = new Opiskelija("Jussi", "Juonio", 123, "Keskuskuja 15");
        System.out.println(opiskelija2.toString());

        System.out.println(opiskelija2.getEtunimi());
        System.out.println(opiskelija2.getSukunimi());
        System.out.println(opiskelija2.getOpiskelijanumero());
        System.out.println(opiskelija2.getOsoite());

        opiskelija1.setEtunimi("Matti");
        opiskelija1.setSukunimi("Mainio");
        opiskelija1.setOpiskelijanumero(123);
        opiskelija1.setOsoite("Kauppakatu 12");

        System.out.println(opiskelija1.toString());


    }
}
