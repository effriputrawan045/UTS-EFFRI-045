import java.util.ArrayList;

class Transaksi {
    private ArrayList<Barang> daftar = new ArrayList<>();

    public void tambahBarang(Barang b) {
        daftar.add(b);
    }

    public int hitungTotal() {
        int total = 0;
        for (Barang b : daftar) {
            total += b.getHarga();
        }
        return total;
    }
}