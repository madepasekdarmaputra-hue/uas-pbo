public abstract class MenuItem {

    protected String nama;
    protected double harga;
    protected int stok;

    public MenuItem(String nama, double harga, int stok) {
        this.nama = nama;
        this.harga = harga;
        this.stok = stok;
    }

    public String getNama() {
        return nama;
    }

    public double getHarga() {
        return harga;
    }

    public int getStok() {
        return stok;
    }

    public void kurangiStok(int jumlah)
            throws StokHabisException {

        if (stok < jumlah) {
            throw new StokHabisException(
                    "Stok " + nama + " tidak mencukupi!");
        }

        stok -= jumlah;
    }

    public abstract void tampilInfo();
}