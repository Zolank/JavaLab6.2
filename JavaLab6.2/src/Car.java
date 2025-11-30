class Car implements CarbonFootprint {
    private String brand;
    private double fuelUsed;

    public Car(String brand, double fuelUsed) {
        this.brand = brand;
        this.fuelUsed = fuelUsed;
    }

    public double getCarbonFootprint() {
        return fuelUsed * 2.31;
    }

    public String getBrand() { return brand; }
}