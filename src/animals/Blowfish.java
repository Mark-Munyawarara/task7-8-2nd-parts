package animals;

public class Blowfish extends Fish implements AnimalBehavior , AnimalMove {
    private boolean isPoisonous;

    public Blowfish() {
        super();
        this.isPoisonous = true;
    }

    public Blowfish(String name, int age, double weight, String waterType, boolean isPoisonous) {
        super(name, age, weight, waterType);
        this.isPoisonous = isPoisonous;
    }

    public Blowfish(String name) {
        super(name);
        this.isPoisonous = true;
    }

    @Override
    public void eat() {
        System.out.println(name + " eats small crustaceans.");
    }

    @Override
    public void getVoice() {
        System.out.println(name + " makes no sound, just bubbles...");
    }

    @Override
    public void sleep() {
        System.out.println(name + " sleeps underwater");
    }

    @Override
    public void move() {
        System.out.println(name + " swims ");
    }

    public void inflate() {
        System.out.println(name + " inflates like a balloon!");
    }

    public boolean isPoisonous() { return isPoisonous; }
    public void setPoisonous(boolean poisonous) { isPoisonous = poisonous; }

    @Override
    public String toString() {
        return super.toString() + ", Is Poisonous: " + isPoisonous;
    }



}
