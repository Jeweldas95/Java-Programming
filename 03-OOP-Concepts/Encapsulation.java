public class Encapsulation {
    public static void main(String[] args) {
        Counter counter = new Counter();
        counter.increment();
        System.out.println("Count: " + counter.getCount());
    }

    private static class Counter {
        private int count;

        private void increment() {
            count++;
        }

        private int getCount() {
            return count;
        }
    }
}
