package pertemuan16;

public class Main {
    public static void main(String[] args) {
//        Shape shape1 = new Shape("biru");
        Lingkaran lingkaran1 = new Lingkaran("biru", 14);
        System.out.println(lingkaran1.hitungLuas());
        System.out.println(lingkaran1.hitungKeliling());
        lingkaran1.displayInfo();

        PersegiPanjang persegiPanjang1 = new PersegiPanjang("merah", 10, 20);
        System.out.println(persegiPanjang1.hitungLuas());
        System.out.println(persegiPanjang1.hitungKeliling());
        persegiPanjang1.displayInfo();
    }
}