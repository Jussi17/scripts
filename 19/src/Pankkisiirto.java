public class Pankkisiirto implements Maksutapa {
    private String tilinumero;
    private String pankinNimi;

    public Pankkisiirto(String tilinumero, String pankinNimi) {
        this.tilinumero = tilinumero;
        this.pankinNimi = pankinNimi;
    }

    @Override
    public boolean maksa(double summa) {
        if (summa <= MAKSURAJA) {
            System.out.printf("Maksu pankkisiirrolla onnistui: %.1f€%n", summa);
            return true;
        } else {
            System.out.printf("Maksu pankkisiirrolla epäonnistui, maksurajan ylitys%n");
            return false;
        }
    }
}