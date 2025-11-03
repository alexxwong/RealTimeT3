class Runway {
    synchronized void takeOff(String airplane) throws InterruptedException {
        System.out.println(airplane + " is taking off.");
        Thread.sleep(1000);
        System.out.println(airplane + " has taken off.\n");
    }
}

class Flight extends Thread {
    String airplane;
    Runway r;

    Flight(String airplane, Runway r) {
        this.airplane = airplane;
        this.r = r;
    }

    public void run() {
        try {
            r.takeOff(airplane);
        } catch (InterruptedException e) {
            System.out.println(airplane + " takeoff interrupted due to bad weather.");
        }
    }
}

public class controller {
    public static void main(String[] args) throws Exception {
        Runway r = new Runway();

        Flight f = new Flight("MAS01 EL-MARIACHI", r);
        Flight f1 = new Flight("MAS02 EUDORA", r);
        Flight f2 = new Flight("MAS03 DEJAVU (VIP)", r);
        Flight f3 = new Flight("MAS04 UTOPIA", r);

        f.setPriority(Thread.NORM_PRIORITY);
        f1.setPriority(Thread.MIN_PRIORITY);
        f2.setPriority(Thread.MAX_PRIORITY);
        f3.setPriority(Thread.NORM_PRIORITY);

        f.start();
        f1.start();
        f2.start();
        f3.start();

        Thread.sleep(3000);
        System.out.println("\n[CONTROL TOWER] Flight MAS04 UTOPIA delayed due to heavy rain!\n");
        f3.interrupt();

        f.join();
        f1.join();
        f2.join();
        f3.join();

        System.out.println("\nAll flights completed. control tower signing off.");
    }
}
