public class Makanan extends MenuItem {

    public Makanan(String nama,
                   double harga,
                   int stok) {

        super(nama, harga, stok);
    }

    @Override
    public void tampilInfo() {

        System.out.println(
                "Makanan : " + nama +
                " | Harga : Rp" + harga +
                " | Stok : " + stok);
    }
}