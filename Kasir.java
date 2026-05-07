class Kasir {
    private String nama;

    public Kasir(String nama) {
        this.nama = nama;
    }

    public void prosesTransaksi(Transaksi t, Pembayaran p) {
        int total = t.hitungTotal();
        System.out.println("Kasir: " + nama); // <-- dipakai di sini
        System.out.println("Total belanja: " + total);
        p.bayar(total);
    }
}