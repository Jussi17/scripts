public class Supersaastotili extends Tili{
    public Supersaastotili(String tilinumero, String omistaja, double saldo, double korkoprosentti) {
        super(tilinumero, omistaja, saldo, korkoprosentti);

    }

    @Override
    public double laskeVuosiKorkotuotto() {
        double saldo = getSaldoEuroa();
        double korko = getVuosikorko();

        if (saldo <= 10000) {
            return saldo * (korko / 100);
        } else {
            double perusOsa = 10000 * (korko / 100);
            double bonusOsa = (saldo - 10000) * ((korko + 3.0) / 100);
            return perusOsa + bonusOsa;
        }
    }

    @Override
    public void tulostaTilinTiedot() {
        System.out.printf("%s,  %s: Supersaastotilin saldo on %.2f €, korkoprosentilla %.2f vuosikorko on %.2f €%n",
                getTilinumero(), getOmistaja(), getSaldoEuroa(), getVuosikorko(), laskeVuosiKorkotuotto());
    }
}
