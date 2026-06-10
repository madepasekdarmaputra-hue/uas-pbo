public class DetailPesanan {

    private MenuItem item;
    private int jumlah;

    public DetailPesanan(MenuItem item,
                         int jumlah) {

        this.item = item;
        this.jumlah = jumlah;
    }

    public MenuItem getItem() {
        return item;
    }

    public int getJumlah() {
        return jumlah;
    }

    public double subtotal() {
        return item.getHarga() * jumlah;
    }
}