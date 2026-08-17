package multithreading;

public class MyRunnable implements Runnable{

	public void run() {
	for(int i=0;i<5;i++) {
		System.out.println("Thread is running"+Thread.currentThread().getName());
		try {
			Thread.sleep(3000);
		}catch(InterruptedException e) {
			e.printStackTrace();
		}
	}
		}
	
public static void main(String[] args) {
	 Thread t=new Thread(new MyRunnable());
	
	 t.start();
	
}
}