public class ProsesPesananThread
        implements Runnable {

    @Override
    public void run() {

        try {

            System.out.println(
                    "\nPesanan sedang diproses...");

            Thread.sleep(3000);

            System.out.println(
                    "Pesanan selesai diproses.");

        } catch (InterruptedException e) {

            System.out.println(
                    e.getMessage());
        }
    }
}