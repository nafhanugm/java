package pertemuan13;

public class Main {
    public static void main(String[] args) {
        Kucing kucing1 = new Kucing("Boba", "Abu-Abu");
        System.out.println(kucing1.name);
        kucing1.tampilkanKalungLeher();
        System.out.println(kucing1.jumlahKucing);

        Kucing kucing2 = new Kucing("Asep", "Oren");
        System.out.println(kucing2.name);
        kucing2.tampilkanKalungLeher();
        System.out.println(kucing2.jumlahKucing);

        System.out.println(kucing2.tempatPenampungan);
        System.out.println(kucing1.tempatPenampungan);

        Kucing.tampilkanTempatPenampunganHewan();

        System.out.println(Kalkulator.tambah(10, 20));
        System.out.println(Kalkulator.hitungVolumeTabung(10, 10));
    }
}
