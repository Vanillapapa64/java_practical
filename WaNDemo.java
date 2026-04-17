package btech2020M2.threadsPrgms;

class SharedData {

    int data;
    boolean writeme = true;

    public synchronized void produce(int x) {
        if (writeme = false) 
            {
                try {
                    wait();
                } catch (Exception e) 
                { }
            }
                data = x;
                System.out.println("produces: " + x);
                writeme = false;
                notify();  
        }
    
    public synchronized int consume() {
        if (writeme = true) {
            try {
                wait();
            } catch (Exception e) {
            }
        }
        writeme = true;
        System.out.println("Consumes: " );
        notify();
        return data;
    }
}

class Prdcr extends Thread {

    SharedData d;

    Prdcr(SharedData dd) {
        d = dd;
    }

    public void run() {
        for (int i = 0; i < 5; i++) {
            d.produce(i);
        }
    }
}

class Cnsmr extends Thread {

    SharedData d;

    Cnsmr(SharedData dd) {
        d = dd;
    }

    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println("Consumed value i :" + d.consume());
        }
    }
}

public class WaNDemo {

    public static void main(String[] args) {
        SharedData d = new SharedData();
        Prdcr p = new Prdcr(d);
        Cnsmr c = new Cnsmr(d);
        p.start();
        c.start();
    }
}
