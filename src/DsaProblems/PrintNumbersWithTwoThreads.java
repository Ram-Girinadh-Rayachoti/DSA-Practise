package codingQuestions;

public class PrintNumbersWithTwoThreads {
    static int counter = 1;
    static final Object lock = new Object();

    public static void main(String[] args) {
        new Thread(() -> print(1), "Thread-1").start(); // prints 1,3,5,7,9
        new Thread(() -> print(2), "Thread-2").start(); // prints 2,4,6,8,10
    }

    static void print(int start) {
        for (int i = start; i <= 10; i += 2) {
            synchronized (lock) {
                while (counter != i) {
                    try {
                        lock.wait();
                    } catch (InterruptedException e) {
                        return;
                    }
                }
                System.out.println(Thread.currentThread().getName() + " : " + counter++);
                lock.notify();
            }
        }
    }
}
