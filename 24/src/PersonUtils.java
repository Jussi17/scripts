import java.util.ArrayList;
import java.util.List;

public class PersonUtils {
    public static List<Person> alustaHenkilot() {
        return new ArrayList<>(List.of(
                new Person("Anna", 28, 165),
                new Person("Mikko", 32, 180),
                new Person("Ella", 24, 170),
                new Person("Teemu", 35, 0),
                new Person("Laura", 30, 168)
        ));
    }

    public static void lajitteleHenkilot(List<Person> people, int choice) {
        if (people == null || people.isEmpty()) return;

        switch (choice) {
            case 1 -> people.sort((p1, p2) -> {
                if (p1.name == null && p2.name == null) return 0;
                if (p1.name == null) return -1;
                if (p2.name == null) return 1;
                return p1.name.compareTo(p2.name);
            });
            case 2 -> people.sort((p1, p2) -> Integer.compare(p1.age, p2.age));
            case 3 -> {
                for (Person p : people) {
                    if (p.height == 0) p.height = 180;
                }
                people.sort((p1, p2) -> Integer.compare(p1.height, p2.height));
            }

            default -> {}
        }
    }

    public static void tulostaHenkilot(List<Person> people) {
        if (people == null) return;
        for (Person person : people) {
            System.out.println(person);
        }
    }
}