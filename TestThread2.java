
class Counter implements Runnable {

    private Thread counterThread = null;
    private int[] numbers;

    public Counter(int[] numbers) {
        this.numbers = numbers;

        if (counterThread == null) {
            counterThread = new Thread(this);
            counterThread.start();
        }
    }

    public void run() {
        int first = -1;
// test
        for (int i = 0; i < numbers.length; i++) {

            if (numbers[i] % 2 == 0) {

                if (first == -1) {
                    first = numbers[i];
                } else {
                    int sum = first + numbers[i];

                    System.out.println(
                        first + " + " + numbers[i] + " = " + sum
                    );

                    first = -1;
                }
            }
        }

        if (first != -1) {
            System.out.println(
                "Numar fara pereche: " + first
            );
        }
    }
}

public class TestThread2 {

    public static void main(String args[]) {

        int[] numbers = {1, 2, 3, 4, 5, 6, 8, 10};

        Counter cnt1;

        // Lansarea firului de executie
        cnt1 = new Counter(numbers);
    }
}
