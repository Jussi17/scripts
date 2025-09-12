public class PayPal implements Maksutapa {
    private String sahkoposti;
    private String salasana;

    public PayPal(String sahkoposti, String salasana) {
        this.sahkoposti = sahkoposti;
        this.salasana = salasana;
    }

    @Override
    public boolean maksa(double summa) {
        if (summa <= MAKSURAJA) {
            System.out.printf("Maksu PayPalilla onnistui: %.1f€%n", summa);
            return true;
        } else {
            System.out.printf("Maksu PayPalilla epäonnistui, maksurajan ylitys%n");
            return false;
        }
    }
}
