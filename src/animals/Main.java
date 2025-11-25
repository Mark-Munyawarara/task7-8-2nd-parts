package animals;

public class Main {
    public static void main(String[] args) {

        Animal[] animals = {
                new Dog("Buddy", 5, 12.5, true, "Labrador"),
                new Pigeon("Sky", 2, 0.4, "Gray", "Rock Dove"),
                new Blowfish("Puffy", 1, 0.8, "Saltwater", true)
        };


        System.out.println("\n Animal Movements ");
        for (Animal a : animals) {
            a.move();
        }

        System.out.println("\n Animal Names ");
        for (Animal a : animals) {
            AnimalName.name(a.getName());
        }

        System.out.println("\n Animal Sleep Behavior ");
        AnimalBehavior[] behaviors = {
                new Dog("Bucky "),
                new Pigeon("Emma "),
                new Blowfish("Jeff ")
        };

        for (AnimalBehavior b : behaviors) {
            b.sleep();
        }
    }
}

