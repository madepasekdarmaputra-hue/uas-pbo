import java.util.ArrayList;

public class Order implements CetakStruk {

    private ArrayList<DetailPesanan> daftarPesanan =
            new ArrayList<>();

    public void tambahItem(MenuItem item,
                           int jumlah) {

        daftarPesanan.add(
                new DetailPesanan(item, jumlah));
    }

    public double hitungTotal() {

        double total = 0;

        for (DetailPesanan detail :
                daftarPesanan) {

            total += detail.subtotal();
        }

        return total;
    }

    @Override
    public void cetak() {

        System.out.println(
                "\n===== DETAIL PESANAN =====");

        for (DetailPesanan detail :
                daftarPesanan) {

            System.out.println(
                    detail.getItem().getNama() +
                    " x " +
                    detail.getJumlah() +
                    " = Rp" +
                    detail.subtotal());
        }

        System.out.println(
                "Total = Rp" +
                hitungTotal());
    }
}