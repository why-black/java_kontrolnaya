public final class Car {
    private final String plate;
    private final String model;
    private final int year;
    private final int mileageKm;
    private final boolean available;

    public Car(String plate, String model, int year, int mileageKm, boolean available) {
        if (plate == null || plate.isBlank()) {
            throw new IllegalArgumentException("Plate cant be empty");
        }
        if (model == null || model.isBlank()) {
            throw new IllegalArgumentException("Model cant be empty");
        }
        if (year < 1990 || year > 2026) {
            throw new IllegalArgumentException("Bad year");
        }
        if (mileageKm < 0) {
            throw new IllegalArgumentException("Bad mileage");
        }
        this.plate = plate;
        this.model = model;
        this.year = year;
        this.mileageKm = mileageKm;
        this.available = available;
    }
    public String getPlate(){
        return plate;
    }
    public String getModel(){
        return model;
    }
    public int getYear(){
        return year;
    }
    public int getMileageKm(){
        return mileageKm;
    }
    public boolean isAvailable(){
        return available;
    }
    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if (!(o instanceof Car)) return false;
        return plate.equals(((Car) o).plate);
    }
    @Override
    public int hashCode(){
        return plate.hashCode();
    }
    @Override
    public String toString(){
        return plate + " " + model + " " + year + " " + mileageKm + " " + available;
    }
}