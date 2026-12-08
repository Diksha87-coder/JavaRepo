class MyThread extends Thread {

    // Overriding run() method
    public void run() {
        System.out.println("Hello");
    }
}

public class B {

    public static void main(String args[]) {

        MyThread t1 = new MyThread();

        // Starting the thread
        t1.start();
    }
}