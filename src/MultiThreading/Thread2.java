package MultiThreading;

public class Thread2 extends Thread {
    public Thread2() {
        start();
    }

    @Override
    public void run() {
        try {
            System.out.println("Printing the numbers in descending order");

            for (int j = 10; j >= 1; j--) {
                System.out.println("j is : " + j);
                Thread.sleep(100);   // it will make thread sleep for 1 ms

            }
        } catch (Exception e) {
            System.out.println("Exception Occured :" + e.getMessage() + " " + e.getClass());

        }

    }
}
