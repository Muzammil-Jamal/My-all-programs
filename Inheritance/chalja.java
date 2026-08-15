package Inheritance;

// Grand Parent
class Organism {
    boolean isAlive;

    Organism() {
        isAlive = true;
    }
}

// Parent
class Animal extends Organism {

    void eat() {
        System.out.println("The animal eats according to their nature whether they are herbivorous or carnivorous");
    }
}

// Child
class Dog extends Animal {
    int lives = 3;
}

// Child
class Cat extends Animal {
    int lives = 9;
}

// Another Child of Organism
class Plant extends Organism {

    void Photosynthesis() {
        System.out.println("All the plants absorb sunlight as their food");
    }
}

// Main Class
public class chalja {

    public static void main(String[] args) {

        Dog dog = new Dog();
        Cat cat = new Cat();
        Plant plant = new Plant();

        System.out.println(dog.isAlive);
        System.out.println(cat.isAlive);

        dog.eat();
        cat.eat();

        System.out.println(dog.lives);
        System.out.println(cat.lives);

        System.out.println(plant.isAlive);

        plant.Photosynthesis();
    }
}