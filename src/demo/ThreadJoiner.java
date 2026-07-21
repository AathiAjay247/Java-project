package demo;


class MyThread extends Thread {
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Child Thread : "+ i);
            
        }
    }
}
public class ThreadJoiner {
	 public static void main(String[] args) throws InterruptedException {

	        MyThread t = new MyThread();

	        t.start();
            t.sleep(3000);
	        t.join(); 

	        System.out.println("Main Thread Finished");
	    }
}
