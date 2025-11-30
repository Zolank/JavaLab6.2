
class Building implements CarbonFootprint {
    private String name;
    private double electricityUsed, gasUsed;

    public Building(String name, double electricityUsed, double gasUsed) {
        this.name = name;
        this.electricityUsed = electricityUsed;
        this.gasUsed = gasUsed;
    }

    public double getCarbonFootprint() {
        return electricityUsed * 0.000233 + gasUsed * 2.0;
    }

    public String getName() { return name; }
}