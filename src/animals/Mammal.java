package animals;

public class Mammal extends Animal {
    private boolean hasfur;

    public Mammal() {
        super();
        this.hasfur = true;
    }

    public Mammal(String name , int age, double weight ,  boolean hasfur) {
        super(name, age, weight);
        this.hasfur = hasfur;
    }

    public Mammal(String name , int age, double weight) {
        super(name);
        this.hasfur = true;
    }

    public Mammal(String name) {
        super(name);
        this.hasfur = true;
    }

    @Override
    public void eat() {
        System.out.println(name + "is eating like a Mammal");
    }

    @Override
    public void getVoice() {
    System.out.println(name + "makes mammal sounds");
    }

    public boolean isHasfur() { return hasfur; }
    public void setHasfur(boolean hasfur) { this.hasfur = hasfur; }

    @Override
    public String toString() {
        return super.toString() + ", Has Fur" + hasfur;
    }
}
