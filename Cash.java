class Cash extends Pembayaran {
    @Override
    void bayar(int total) {
        System.out.println("Bayar cash: " + total);
    }
}
