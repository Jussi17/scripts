public class OsakeOsto {
    private int maara;
    private double hinta;
    private java.time.LocalDate ostopvm;

    public OsakeOsto(int maara, double hinta, java.time.LocalDate ostopvm) {
        this.maara = maara;
        this.hinta = hinta;
        this.ostopvm = ostopvm;
    }

    public int getKappalemaara() {
        return maara;
    }
    public double getOstohinta() {
        return hinta;
    }
    public java.time.LocalDate getOstopaivamaara() {
        return ostopvm;
    }

    public int setKappalemaara(int maara) {
        this.maara = Math.max(maara, 0);
        return this.maara;
    }
    public double setOstohinta(double hinta) {
        this.hinta = Math.max(hinta, 0);
        return this.hinta;
    }
    public java.time.LocalDate setOstopaivamaara(java.time.LocalDate ostopvm) {
        if (ostopvm.isAfter(java.time.LocalDate.now())) {
            this.ostopvm = java.time.LocalDate.now();
        } else {
            this.ostopvm = ostopvm;
        }
        return this.ostopvm;
    }

    public double palautaSijoitettuPaaoma(){
        return maara * hinta;
    }

    public double palautaYhdenVuodenTuotto(double tuottopros){
        return palautaSijoitettuPaaoma() * tuottopros / 100;
    }

    public double palautaTuotto(double tuottopros, int vuodet){
        return palautaSijoitettuPaaoma() * tuottopros / 100 * vuodet;
    }

    @Override
    public String toString() {
        return maara + "," + hinta + "," + ostopvm;
    }
}
