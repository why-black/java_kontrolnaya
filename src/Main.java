import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Garage garage = new Garage();

        garage.add(new Car("A123BC", "Lada Vesta", 2019, 45_000, true));
        garage.add(new Car("B456DE", "Lada Vesta", 2022, 12_000, true));
        garage.add(new Car("C789FG", "Toyota Camry", 2015, 120_000, false));
        garage.add(new Car("D001HI", "Toyota Camry", 2020, 60_000, true));
        garage.add(new Car("E234JK", "Kia Rio", 2024, 3_000, true));

        System.out.println(garage.getAll());

        System.out.println(garage.findByPlate("C789FG"));

        System.out.println(garage.availablePlatesNewerThan(2018));

        Map<String, List<Car>> byModel = garage.groupByModel();
        System.out.println(byModel);

        System.out.println(garage.remove("A123BC"));

        try {
            garage.add(new Car("", "Broken", 2020, 0, true));
        } catch (IllegalArgumentException e) {
            System.out.println("Hold up: " + e.getMessage());
        }

        try {
            garage.add(new Car("B456DE", "Lada Vesta", 2022, 12_000, true));
        } catch (IllegalArgumentException e) {
            System.out.println("Hold up: " + e.getMessage());
        }
    }
}