class User {
    String nama;

    public User(String nama) {
        this.nama = nama;
    }

    public void login() {
        System.out.println(nama + " login");
    }
}