public class ClassesObjects {
    public static void main(String[] args) {
        Greeter greeter = new Greeter("Java");
        greeter.sayHello();
    }

    private static class Greeter {
        private final String name;

        private Greeter(String name) {
            this.name = name;
        }

        private void sayHello() {
            System.out.println("Hello, " + name + "!");
        }
    }
}
