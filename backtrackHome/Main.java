package backtrackHome;


public class Main {
    public static void main(String[] args) throws InterruptedException {
    	Thread worker = new Thread(() -> {
    	    try {
    	        System.out.println("Worker going to sleep for 10 seconds...");
    	        Thread.sleep(10_000);
    	    } catch (InterruptedException e) {
    	        // Wakes up here immediately when main calls worker.interrupt()!
    	        System.out.println("Worker was woken up early! Cleaning up and exiting.");
    	    }
    	});

    	worker.start();
    	Thread.sleep(1000);  // Wait 1 second
    	worker.interrupt();  // Wakes worker up 9 seconds early
    	
//        Thread worker = new Thread(() -> {
//            // Track 2: This code runs on the WORKER thread
//        	int i=0;
//            while (!Thread.currentThread().isInterrupted()) {
//                System.out.println("Worker is working..."+ i++);
//            }
//            System.out.println("Worker noticed the interrupt and stopped!");
//        });
//
//        // Track 1: This code runs on the MAIN thread
//        worker.start();       // 1. Launches Track 2, then IMMEDIATELY moves to line 2
//        Thread.sleep(10);    // 2. Main thread pauses for 100ms (Worker keeps printing!)
//        worker.interrupt();   // 3. Main thread flips Worker's flag to true
//        System.out.println("Main thread is done.");
    }
    
    
}

