package No3;

public class Kubus {
    
    private double sisi;

    public Kubus(double sisi) {
        this.sisi = sisi;
    }

    public double hitungVolume() {
        return sisi * sisi * sisi;
    }

    public void tampilkanVolume() {
        System.out.println("Volume kubus = " + hitungVolume());
    }
}