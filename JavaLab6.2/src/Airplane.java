class Airplane implements CarbonFootprint {
    private String name;
    private double distanceInKilometers;
    private double emissionFactorPerKilometer;
    private int numberOfPassengers;

    public Airplane(String name, double distanceInKilometers, double emissionFactorPerKilometer, int numberOfPassengers) {
        this.name = name;
        this.distanceInKilometers = distanceInKilometers;
        this.emissionFactorPerKilometer = emissionFactorPerKilometer;
        this.numberOfPassengers = numberOfPassengers;
    }

    public double getCarbonFootprint() {
        return (emissionFactorPerKilometer * distanceInKilometers) / numberOfPassengers;
    }

    public String getName() { return name; }
}
