public class Inheritance {
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.eat();
        dog.bark();
    }

    private static class Animal {
        protected void eat() {
            System.out.println("The animal is eating.");
        }
    }

    private static class Dog extends Animal {
        private void bark() {
            System.out.println("The dog is barking.");
        }
    }
}
