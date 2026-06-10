public class Customer implements Diskon {

    private String nama;

    public Customer(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }

    @Override
    public double hitungDiskon(double total) {
        return total * 0.10;
    }
}