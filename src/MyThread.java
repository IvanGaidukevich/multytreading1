import java.util.concurrent.atomic.AtomicInteger;

public class  MyThread extends Thread{
    private String name;
    private static AtomicInteger counter = new AtomicInteger(0);

    public MyThread(String name) {
        this.name = name;
    }

    public static int getCounter() {
        return counter.get();
    }

    @Override
    public void run() {
        for (int i=0; i < 1000; i++){
            counter.incrementAndGet();
        }
        System.out.println("Поток " + name + " завершен");
    }
}


