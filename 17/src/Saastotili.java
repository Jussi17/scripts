public class Saastotili extends Tili{
    public Saastotili(String tilinumero, String omistaja, double saldo, double korkoprosentti) {
        super(tilinumero, omistaja, saldo, korkoprosentti);

    }

    @Override
    public double laskeVuosiKorkotuotto() {
        return getSaldoEuroa() * (getVuosikorko() / 100);
    }

    @Override
    public void tulostaTilinTiedot() {
        System.out.printf("%s,  %s: Saastotilin saldo on %.2f €, korkoprosentilla %.2f vuosikorko on %.2f €%n",
                getTilinumero(), getOmistaja(), getSaldoEuroa(), getVuosikorko(), laskeVuosiKorkotuotto());
    }
}
