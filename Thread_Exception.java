class MyThread extends Thread {

    public void run() {

        try {
            int number = 10;
            int result = number / 0;

            System.out.println(result);
        }
        catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        }

        System.out.println("Thread is running");
    }
}

public class B {

    public static void main(String args[]) {

        MyThread t1 = new MyThread();

        t1.start();

        System.out.println("Main thread is running");
    }
}