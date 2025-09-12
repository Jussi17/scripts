import java.util.ArrayList;

public class MathUtils {
    public static double LaskeYhteen(ArrayList<Double> luvut) {
        if (luvut == null || luvut.isEmpty()) {
            return 0;
        }
        double summa = 0;
        for (Double luku : luvut) {
            summa += luku;
        }
        return summa;
    }

    public static double SuurinLuku(ArrayList<Double> luvut) {
        if (luvut == null || luvut.isEmpty()) {
            return Double.MIN_VALUE;
        }
        double suurin = Double.NEGATIVE_INFINITY;
        for (Double luku : luvut) {
            if (luku > suurin) {
                suurin = luku;
            }
        }
        return suurin;
    }

    public static double LaskeKeskiarvo(ArrayList<Double> luvut) {
        if (luvut == null || luvut.isEmpty()) {
            return 0;
        }
        double summa = LaskeYhteen(luvut);
        return summa / luvut.size();
    }
}
