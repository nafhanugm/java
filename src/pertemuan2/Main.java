package pertemuan2;

public class Main {
    public static void main(String[] args) {
        Siswa siswa1 = new Siswa("Leo", "Laki-laki", "00001", 16, 11);
        System.out.println(siswa1.noAbsen);
        siswa1.noAbsen = 17;
        siswa1.tingkat = 10;
        System.out.println(siswa1.noAbsen);
        System.out.println(siswa1.nama);
        siswa1.belajar();
        siswa1.gantiNama("Andi");
        System.out.println(siswa1.nama);
    }
}


// Mobil
// warna, merk, plat, kecepatan, harga
// ganti warna, gas, rem, mundur
//