import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class Garage {
    private final Map<String, Car> cars = new HashMap<>();

    public void add(Car x){
        if (cars.containsKey(x.getPlate())) {
            throw new IllegalArgumentException("Already have " + x.getPlate());
        }
        cars.put(x.getPlate(), x);
    }
    public Optional<Car> findByPlate(String plate){
        return Optional.ofNullable(cars.get(plate));
    }
    public boolean remove(String plate){
        return cars.remove(plate) != null;
    }
    public List<Car> getAll(){
        return new ArrayList<>(cars.values());
    }
    public List<String> availablePlatesNewerThan(int year){
        return cars.values().stream()
                .filter(c -> c.isAvailable() && c.getYear() > year)
                .sorted((a, b) -> a.getMileageKm() - b.getMileageKm())
                .map(Car::getPlate)
                .collect(Collectors.toList());
    }
    public Map<String, List<Car>> groupByModel(){
        return cars.values().stream()
                .collect(Collectors.groupingBy(Car::getModel));
    }
}