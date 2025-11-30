
import java.util.List;
import java.util.ArrayList;
public class MainCarbonFootprint {
    public static void main(String[] args) {
        List<CarbonFootprint> items = new ArrayList<>();
        items.add(new Building("Office", 12000, 300));
        items.add(new Car("Toyota", 1500));
        items.add(new Airplane("Boeing 747", 10000, 5, 250));

        for (CarbonFootprint item : items) {
            if (item instanceof Building) {
                System.out.println("Building: " + ((Building) item).getName() + ", Carbon Footprint: " + item.getCarbonFootprint());
            } else if (item instanceof Car) {
                System.out.println("Car: " + ((Car) item).getBrand() + ", Carbon Footprint: " + item.getCarbonFootprint());
            } else if (item instanceof Airplane) {
                System.out.println("Airplane: " + ((Airplane) item).getName() + ", Carbon Footprint per passenger: " + item.getCarbonFootprint());
            }
        }
    }
}