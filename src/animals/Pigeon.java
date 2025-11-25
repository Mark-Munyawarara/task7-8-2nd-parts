package animals;

public class Pigeon extends Bird implements AnimalBehavior ,  AnimalMove {
    private String species;

    public Pigeon() {
        super();
        this.species = "Domestic Pigeon";
    }

    public Pigeon(String name , int age, double weight, String featherColor, String species) {
        super(name, age, weight, featherColor);
        this.species = species;
    }

    public Pigeon(String name) {
        super(name);
        this.species = "City Pigeon";
    }

    @Override
    public void eat() {
        System.out.println(name + "pecks at breadcrumbs");
    }

    @Override
    public void getVoice() {
        System.out.println(name + "coos");
    }

    @Override
    public void sleep(){
        System.out.println(name + "sleeps in a nest");
    }

    @Override
    public void move() {
        System.out.println(name + "flies");
    }

    public void flyhome() {
        System.out.println(name + " flies to its nest.");
    }

    public String getSpecies() {return species; }
    public void setSpecies(String species) {this.species = species; }

    @Override
    public String toString() {
        return super.toString() + ", species: " + species;
    }
}
