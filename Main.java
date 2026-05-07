//NAMA : GEDE EFFRI PUTRAWAN
//NIM : 2515101045

public class Main {
    public static void main(String[] args) {

        User user = new User("Effri");
        user.login();

        Barang b1 = new Barang("Buku", 6000);
        Barang b2 = new Barang("Pulpen", 4000);

        Transaksi t = new Transaksi();
        t.tambahBarang(b1);
        t.tambahBarang(b2);

        Kasir kasir = new Kasir("FAIRUZ");

        Pembayaran p = new Cash(); // bisa diganti EWallet
        kasir.prosesTransaksi(t, p);
    }
}