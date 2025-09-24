public class MyRunnable implements Runnable{
    private String name;
    private static int counter = 0;

    public MyRunnable(String name) {
        this.name = name;
    }

    public static int getCounter() {
        return counter;
    }

    @Override
    public void run() {
        for (int i=0; i < 1000; i++){
            incrementCounter();
        }
        System.out.println("Поток " + name + " завершен");
    }

    private static synchronized void incrementCounter(){
        counter++;
    }
}
