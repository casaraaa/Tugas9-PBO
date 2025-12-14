package No4;

public class Hewan {
    private String nama; // ✅ akses private

    public Hewan(String nama) {
        this.nama = nama;
    }

    public void makan() {
        System.out.println(nama + " sedang makan.");
    }

    // ✅ getter untuk akses nama dari subclass
    public String getNama() {
        return nama;
    }
}