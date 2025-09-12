

import java.io.File;
import java.io.PrintWriter;
import java.lang.reflect.Array;
import java.util.*;

/*
Tee ohjelma joka arpoo lottorivin ja vertaa ohjelman arpomaan toteutuneeseen lottoriviin (luvut väliltä 1-40).
Aina vertauksen jälkeen ohjelma ilmoittaa montako oli oikein ja mitkä ne olivat.
Ohjelmassa ei tarvitse välittää lisänumeroista. Esimerkiksi järjestelmän arpoma
rivi voisi olla 4, 6, 8, 11, 14, 25, 29.
Ohjelman tulee kysyä käyttäjältä, haluaako se uuden arvottavan lottorivin.
Jos vastaus on kyllä, niin  sen jälkeen ohjelma  suorittaa arvonnan ja vertailun.
Jos vastaus on ei, niin ohjelma päättyy. Ohjelman tulostus voisi näyttää
kutakuinkin seuraavalta:

Veikkauksen lottorivi on:
[14, 20, 40, 16, 26, 8, 35]
Haluatko arpoa rivin (k= kyllä, e = ei)? k
Ohjelma arpoi sinulle rivin:
[24, 27, 10, 13, 5, 18, 29]
Oikein oli 0 kpl, jotka olivat []
Haluatko arpoa rivin (k= kyllä, e = ei)? k
Ohjelma arpoi sinulle rivin:
[7, 37, 35, 12, 8, 32, 31]
Oikein oli 2 kpl, jotka olivat [8, 35]
Haluatko arpoa rivin (k= kyllä, e = ei)?

Käytä seuraafia funktioita:

    public static int[] arvoLottorivi() {  //Palauttaa arvottuja numeroita 7 kpl siten että sama numero ei toistu.

}

    public static void tulostaRivi(int[] veikkauksenrivi) { Tulostaa arvotut numerot esimerkkitulosteen muodossa
    }
    public static ArrayList<Integer> tsekkaaOsumat(int[] veikkauksenrivi, int[] asiakasrivi) {
        palauttaa listassa osumat
    }
    public static void tulostaOsumat(ArrayList<Integer> osumat) {
        Tulostaa osumat esimerkkitulosteen muodossa
    }
*/

public class my_code {

    public static int[] arvoLottorivi() {
        Set<Integer> numerot = new HashSet<>();
        Random random = new Random();
        while (numerot.size() < 7) {
            numerot.add(random.nextInt(40) + 1);
        }
        int[] rivi = new int[7];
        int i = 0;
        for (int numero : numerot) {
            rivi[i++] = numero;
        }
        return rivi;
    }

    public static void tulostaRivi(int[] veikkauksenrivi) {
        System.out.println(Arrays.toString(veikkauksenrivi));
    }

    public static ArrayList<Integer> tsekkaaOsumat(int[] veikkauksenrivi, int[] asiakasrivi) {
        ArrayList<Integer> osumat = new ArrayList<>();
        for (int i : veikkauksenrivi) {
            for (int j : asiakasrivi) {
                if (i == j) {
                    osumat.add(i);
                }
            }
        }
        return osumat;
    }

    public static void tulostaOsumat(ArrayList<Integer> osumat) {
        System.out.println("Oikein oli " + osumat.size() + " kpl, jotka olivat " + osumat);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] veikkauksenrivi = arvoLottorivi();
        System.out.println("Veikkauksen lottorivi on:");
        tulostaRivi(veikkauksenrivi);
        while (true) {
            System.out.print("Haluatko arpoa rivin (k= kyllä, e = ei)? ");
            String vastaus = input.nextLine();
            if (vastaus.equalsIgnoreCase("k")) {
                int[] asiakasrivi = arvoLottorivi();
                System.out.println("Ohjelma arpoi sinulle rivin:");
                tulostaRivi(asiakasrivi);
                ArrayList<Integer> osumat = tsekkaaOsumat(veikkauksenrivi, asiakasrivi);
                tulostaOsumat(osumat);
            } else if (vastaus.equalsIgnoreCase("e")) {
                break;
            } else {
                System.out.println("Väärä syöte, yritä uudestaan.");
            }
        }
        input.close();
    }

}