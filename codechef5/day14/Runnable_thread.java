class A implements Runnable {
    public void run() {
        System.out.println("Hii, I'm ANUSHA STEFY");
    }
}

public class Runnable_thread {
    public static void main(String[] args) {
        A r = new A();
        Thread t = new Thread(r);
        t.start();  // Starting the thread
    }
}