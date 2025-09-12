import java.util.Scanner;

public class Kurssisuoritus {
    private String opiskelijanimi;
    private double koepisteet;
    private double tehtavapisteet;

    public Kurssisuoritus() {
        setOpiskelijanimi(null);
        setKoepisteet(0);
        setTehtavapisteet(0);
    }

    public Kurssisuoritus(String opiskelijanimi, double koepisteet, double tehtavapisteet) {
        setOpiskelijanimi(opiskelijanimi);
        setKoepisteet(koepisteet);
        setTehtavapisteet(tehtavapisteet);
    }

    public void setOpiskelijanimi(String opiskelijanimi) {
        if (opiskelijanimi == null || opiskelijanimi.trim().isEmpty()) {
            this.opiskelijanimi = "Olli Opiskelija";
        } else {
            this.opiskelijanimi = opiskelijanimi;
        }
    }

    public void setKoepisteet(double koepisteet) {
        if (koepisteet >= 0 && koepisteet <= 20) {
            this.koepisteet = koepisteet;
        } else {
            this.koepisteet = 0;
        }
    }

    public void setTehtavapisteet(double tehtavapisteet) {
        if (tehtavapisteet >= 0 && tehtavapisteet <= 50) {
            this.tehtavapisteet = tehtavapisteet;
        } else {
            this.tehtavapisteet = 0;
        }
    }

    public String getOpiskelijanimi() { return opiskelijanimi; }
    public double getKoepisteet() { return koepisteet; }
    public double getTehtavapisteet() { return tehtavapisteet; }

    public void kysyTiedot(Scanner scanner) {
        System.out.print("Anna opiskelijanimi: ");
        setOpiskelijanimi(scanner.nextLine());
        System.out.print("Anna koepisteet: ");
        setKoepisteet(Double.parseDouble(scanner.nextLine()));
        System.out.print("Anna tehtavapisteet: ");
        setTehtavapisteet(Double.parseDouble(scanner.nextLine()));
    }

    public int arvosana() {
        int arvosana;
        int korotus = (tehtavapisteet >= 25 && tehtavapisteet <= 50) ? 1 : 0;

        if (koepisteet < 10) return 0;
        else if (koepisteet <= 11) arvosana = 1;
        else if (koepisteet <= 13) arvosana = 2;
        else if (koepisteet <= 15) arvosana = 3;
        else if (koepisteet <= 17) arvosana = 4;
        else arvosana = 5;

        arvosana += korotus;
        return Math.min(arvosana, 5);
    }

    @Override
    public String toString() {
        return opiskelijanimi + "," + koepisteet + "," + tehtavapisteet + "," + arvosana();
    }
}