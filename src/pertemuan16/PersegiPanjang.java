package pertemuan16;

public class PersegiPanjang extends Shape{
    double panjang, lebar;
    public PersegiPanjang(String color, double panjang, double lebar) {
        super(color);
        this.panjang = panjang;
        this.lebar = lebar;
    }

    @Override
    public double hitungLuas() {
        return panjang * lebar;
    }

    @Override
    public double hitungKeliling() {
        return 2 * (panjang + lebar);
    }
}
