public class Practice {

    public synchronized void m1() throws InterruptedException {
        for (int i = 0; i < 5; i++) {
            System.out.println("Current Thread : " + Thread.currentThread().getName());
            Thread.sleep(1000);
        }
    }

    public static void main(String[] args) throws InterruptedException {

        Practice p1 = new Practice();
        Practice p2 = new Practice();

        Thread t1 = new Thread(() -> {
            try {
                p1.m1();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        Thread t2 = new Thread(() -> {
            try {
                p2.m1();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        t1.start();
        t2.start();

    }

}
