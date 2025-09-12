public class Projektinhallinta {
    public static void main(String[] args) {
        Projektipaallikko paallikko = new Projektipaallikko("Matti Mainio", 45, 21);
        Rakennusprojekti projekti = new Rakennusprojekti(
                "Uusi julkinen WC",
                500000,
                paallikko,
                java.time.LocalDate.of(2024, 4, 28),
                java.time.LocalDate.of(2025, 12, 24),
                "Julkinen WC"
        );

        System.out.println("Projektin tiedot:");
        System.out.println(projekti);

        System.out.println("\nSuunnitteluvaihe:");
        projekti.suunnittele();

        System.out.println("\nToteutusvaihe:");
        projekti.toteuta();
    }
}
