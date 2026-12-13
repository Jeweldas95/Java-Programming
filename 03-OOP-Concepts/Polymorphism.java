public class Polymorphism {
    public static void main(String[] args) {
        Animal animal = new Dog();
        animal.speak();
    }

    private static class Animal {
        void speak() {
            System.out.println("The animal makes a sound.");
        }
    }

    private static class Dog extends Animal {
        @Override
        void speak() {
            System.out.println("The dog barks.");
        }
    }
}
