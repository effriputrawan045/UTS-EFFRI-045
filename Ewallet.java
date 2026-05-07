class EWallet extends Pembayaran {
    @Override
    void bayar(int total) {
        System.out.println("Bayar e-wallet: " + total);
    }
}
