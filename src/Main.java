
public class Main {
    public static void main(String[] args) {
//        Thread thread1 = new Thread(new MyRunnable("A"));
//        Thread thread2 = new Thread(new MyRunnable("B"));
//        Thread thread3 = new Thread(new MyRunnable("C"));

        Thread thread1 = new MyThread("A");
        Thread thread2 = new MyThread("B");
        Thread thread3 = new MyThread("C");


        thread1.start();
        thread2.start();
        thread3.start();
        try {
            thread1.join();
            thread2.join();
            thread3.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println(MyThread.getCounter());


    }
}
