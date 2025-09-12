public class Luottokortti implements Maksutapa {
    private String kortinNumero;
    private String voimassaoloaika;

    public Luottokortti(String kortinNumero, String voimassaoloaika) {
        this.kortinNumero = kortinNumero;
        this.voimassaoloaika = voimassaoloaika;
    }

    @Override
    public boolean maksa(double summa) {
        if (summa <= MAKSURAJA) {
            System.out.printf("Maksu luottokortilla onnistui: %.1f€%n", summa);
            return true;
        } else {
            System.out.printf("Maksu luottokortilla epäonnistui, maksurajan ylitys%n");
            return false;
        }
    }
}