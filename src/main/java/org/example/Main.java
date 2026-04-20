// extend Thread
static class PrimeThread extends Thread {
    long minPrime;
    PrimeThread(long minPrime){
        this.minPrime = minPrime;
    }
    public void run(){
        System.out.println("Thread is running by extending Thread " + minPrime);
    }
}

// extend Runnable
class PrimeRun implements Runnable {
    long minPrime;
    PrimeRun(long minPrime){
        this.minPrime = minPrime;
    }
    public void run(){
        System.out.println("Thread is running by implementing Runnable " + minPrime);
    }
}

// Sleep, Interrupts, Joins
static void threadMessage(String message){
    String threadName = Thread.currentThread().getName();
    System.out.format("%s: %s%n", threadName, message);
}
private static class MessageLopp implements Runnable{
    public void run(){
        String importantInfo[] = {
                "Mares eat oats",
                "Does eat oats",
                "Little lambs eat ivy",
                "A kid will eat ivy too"
        };
        try {
            for(int i = 0; i < importantInfo.length; i++){
                Thread.sleep(4000);
                threadMessage(importantInfo[i]);
            }
        } catch (InterruptedException e) {
            threadMessage("I wasn't done!");
        }
    }
}

// Synchronization
public class MsLunch {
    private long c1 = 0;
    private long c2 = 0;
    private Object lock1 = new Object();
    private Object lock2 = new Object();

    public void inc1() {
        synchronized (lock1){
            c1++;
            threadMessage("Here is c1 value after increament: " + c1);
        }
    }

    public void inc2() {
        synchronized (lock2){
            c2++;
            threadMessage("Here is c2 value after increament: " + c1);
        }
    }
}

class LunchTask implements Runnable{
    private MsLunch lunch;

    LunchTask(MsLunch lunch){
        this.lunch = lunch;
    }

    public void run(){
        lunch.inc1();
        lunch.inc2();
    }
}

void main(String[] args) throws InterruptedException {
    // extend Thread
    PrimeThread p = new PrimeThread(143);
    p.start();

    // extend Runnable
    PrimeRun r = new PrimeRun(143);
    r.run();

    // Separation of concerns(task and thread)
    PrimeRun task = new PrimeRun(2525);
    Thread thread = new Thread(task);
    thread.start();

    // Sleep, Interrupts, Joins
    long patience = 60 * 60;
    if(args.length > 0){
        try {
            patience = Long.parseLong(args[0]) * 1000;
        } catch (NumberFormatException e) {
            System.err.println("Argument must be an integer.");
            System.exit(1);
        }
    }
    threadMessage("Starting MessageLoop thread");
    long startTime = System.currentTimeMillis();
    Thread t = new Thread(new MessageLopp());
    t.start();

    threadMessage("Waiting for MessageLoop thread to finish");

    while(t.isAlive()){
        threadMessage("Still waiting...");
        t.join(1000);
        if(((System.currentTimeMillis() - startTime) > patience) && t.isAlive()){
            threadMessage("Tired of waiting!");
            t.interrupt();
            t.join(1000);
        }
    }
    threadMessage("Finally");

    // Synchronization
    MsLunch l1 = new MsLunch();

    Thread t1 = new Thread(new LunchTask(l1));
    Thread t2 = new Thread(new LunchTask(l1));

    t1.start();
    t2.start();
}

//class Task implements Runnable {
//    public void run() {
//        for(int i = 1; i <= 3; i++) {
//            System.out.println(Thread.currentThread().getName() + " " + i);
//        }
//    }
//}
