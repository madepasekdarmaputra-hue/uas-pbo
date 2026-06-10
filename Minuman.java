public class Minuman extends MenuItem {

    public Minuman(String nama,
                   double harga,
                   int stok) {

        super(nama, harga, stok);
    }

    @Override
    public void tampilInfo() {

        System.out.println(
                "Minuman : " + nama +
                " | Harga : Rp" + harga +
                " | Stok : " + stok);
    }
}