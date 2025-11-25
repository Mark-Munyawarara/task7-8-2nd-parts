package animals;

public class Fish extends Animal {
    private String waterType; // e.g., Freshwater, Saltwater

    public Fish() {
        super();
        this.waterType = "Unknown";
    }

    public Fish(String name, int age, double weight, String waterType) {
        super(name, age, weight);
        this.waterType = waterType;
    }

    public Fish(String name) {
        super(name);
        this.waterType = "Freshwater";
    }

    @Override
    public void eat() {
        System.out.println(name + " eats algae.");
    }

    @Override
    public void getVoice() {
        System.out.println(name + " does not make sound.");
    }

    public String getWaterType() { return waterType; }
    public void setWaterType(String waterType) { this.waterType = waterType; }

    @Override
    public String toString() {
        return super.toString() + ", Water Type: " + waterType;
    }
}
