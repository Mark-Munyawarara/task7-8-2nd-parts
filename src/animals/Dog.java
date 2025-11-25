package animals;

public class Dog extends Mammal implements AnimalBehavior, AnimalMove {

    private String breed;

    public Dog() {
        super();
        this.breed = "Mixed";
    }

    public Dog(String name, int age, double weight, boolean hasFur, String breed) {
        super(name, age, weight, hasFur);
        this.breed = breed;
    }

    public Dog(String name) {
        super(name);
        this.breed = "Mixed";
    }

    @Override
    public void eat() {
        System.out.println(name + " is eating kibble.");
    }

    @Override
    public void getVoice() {
        System.out.println(name + " says: Woof!");
    }

    // INTERFACE METHOD IMPLEMENTATION
    @Override
    public void sleep() {
        System.out.println(name + " sleeps like a dog.");
    }

    @Override
    public void move() {
        System.out.println(name + " runs.");
    }

    public void fetchStick() {
        System.out.println(name + " fetches a stick!");
    }

    public String getBreed() { return breed; }
    public void setBreed(String breed) { this.breed = breed; }

    @Override
    public String toString() {
        return super.toString() + ", Breed: " + breed;
    }
}
