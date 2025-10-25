package pertemuan16;

public class Lingkaran extends Shape{
    double jari;

    public Lingkaran(String color, double jari) {
        super(color);
        this.jari = jari;
    }

    @Override
    public double hitungLuas() {
        return 3.14 * jari * jari;
    }

    @Override
    public double hitungKeliling() {
        return 3.14 * (jari + jari);
    }
}
