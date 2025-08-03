public class Main {
    public static void main(String[] args) {

        Shark shark = new Shark();
        SurgeonFish surgeonFish = new SurgeonFish();
        FlyingShark flyingShark = new FlyingShark();
        Insect insect = new Insect();
        // Dynamic Polymorphism
        shark.eat(surgeonFish);         // Shark eats SurgeonFish
        shark.eat(new Shark());         // Shark eats another Shark

        // Static Polymorphism (Overloading)
        flyingShark.eat(new Shark());   // FlyingShark eats Fish
        flyingShark.eat(insect);        // FlyingShark eats Flyable

        // Polymorphic assignments

        Fish fish = new Shark();        // Shark is-a Fish
        Flyable flyer = new FlyingShark(); // FlyingShark is-a Flyable
        fish.swim();                    // Calls Shark swim()
        flyer.fly();                    // Calls FlyingShark fly()
    }
}
