import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static Integer jumlahPesanan = 0;

    public static void main(String[] args) {

        Scanner input =
                new Scanner(System.in);

        Restaurant resto =
                new Restaurant();

        resto.tambahMenu(
                new Makanan(
                        "Nasi Goreng",
                        20000,
                        10));

        resto.tambahMenu(
                new Makanan(
                        "Mie Goreng",
                        18000,
                        10));

        resto.tambahMenu(
                new Minuman(
                        "Extra Joss Susu",
                        7000,
                        20));

        resto.tambahMenu(
                new Minuman(
                        "Jus Jeruk",
                        10000,
                        15));

        Customer customer =
                new Customer("Budi");

        Order order =
                new Order();

        boolean lanjut = true;

        while (lanjut) {

            resto.tampilMenu();

            try {

                System.out.print(
                        "\nPilih Menu : ");

                Integer pilihan =
                        Integer.valueOf(
                                input.nextInt());

                System.out.print(
                        "Jumlah : ");

                Integer jumlah =
                        Integer.valueOf(
                                input.nextInt());

                MenuItem item =
                        resto.getMenu()
                                .get(
                                        pilihan - 1);

                item.kurangiStok(
                        jumlah);

                order.tambahItem(
                        item,
                        jumlah);

                jumlahPesanan += jumlah;

                System.out.println(
                        "Pesanan berhasil ditambahkan.");

            } catch (
                    StokHabisException e) {

                System.out.println(
                        e.getMessage());

            } catch (
                    ArrayIndexOutOfBoundsException e) {

                System.out.println(
                        "Menu tidak tersedia!");

            } catch (
                    IndexOutOfBoundsException e) {

                System.out.println(
                        "Pilihan menu salah!");

            } catch (
                    InputMismatchException e) {

                System.out.println(
                        "Input harus angka!");

                input.nextLine();

            } finally {

                System.out.println(
                        "Proses pemesanan selesai.");
            }

            System.out.print(
                    "\nTambah pesanan lagi? (y/n) : ");

            char jawab =
                    input.next().charAt(0);

            if (jawab == 'n'
                    || jawab == 'N') {

                lanjut = false;
            }
        }

        order.cetak();

        Double total =
                order.hitungTotal();

        Double diskon =
                customer.hitungDiskon(total);

        Double pajak =
                total *
                Konfigurasi.PAJAK;

        Double totalBayar =
                total -
                diskon +
                pajak;

        totalBayar =
                Math.round(
                        totalBayar / 500.0)
                * 500.0;

        System.out.println(
                "\n===== STRUK =====");

        System.out.println(
                "Customer : " +
                customer.getNama());

        System.out.println(
                "Diskon : Rp" +
                diskon);

        System.out.println(
                "Pajak : Rp" +
                pajak);

        System.out.println(
                "Total Bayar : Rp" +
                totalBayar);

        System.out.println(
                "Jumlah Item : " +
                jumlahPesanan);

        Thread t1 =
                new Thread(
                        new ProsesPesananThread());

        Thread t2 =
                new Thread(
                        new NotifikasiThread());

        t1.start();
        t2.start();

        input.close();
    }
}