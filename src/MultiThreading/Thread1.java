package MultiThreading;

public class Thread1 extends Thread {
    public Thread1(){

        start(); //it will start the thread

    }

    @Override
    public void run(){
        try {
            System.out.println("Printing the numbers in ascending order");

            for (int i = 1; i <= 10; i++) {
                System.out.println("i is : " + i);
                Thread.sleep(100);   // it will make thread sleep for 1 ms

            }
        } catch (Exception e){
                System.out.println("Exception Occured :"+ e.getMessage()+" "+e.getClass());

            }

        }


    }

