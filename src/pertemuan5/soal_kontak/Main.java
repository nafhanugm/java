package pertemuan5.soal_kontak;

public class Main {
    public static void main(String[] args) {
        Kontak kontak1 = new Kontak("Leo", "123", "leo aja", "bumi");
        Kontak kontak2 = new Kontak("Superman", "1", "superman aja", "cryptonian");
        DaftarKontak daftar = new DaftarKontak();

        daftar.tambahKontak(kontak1);
        daftar.tambahKontak(kontak2);

        daftar.tampilkanSemuaKontak();

        daftar.cariKontak("Leo");
    }
}
