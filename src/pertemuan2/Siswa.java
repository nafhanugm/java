package pertemuan2;

public class Siswa {
    String nama, gender, nisn;
    int noAbsen, tingkat;

    public Siswa(String nama, String gender, String nisn, int noAbsen, int tingkat) {
        this.nama = nama;
        this.gender = gender;
        this.nisn = nisn;
        this.noAbsen = noAbsen;
        this.tingkat = tingkat;
    }

    void belajar(){
        System.out.println(this.nama + " sedang belajar sampai naik kelas");
        this.tingkat += 1;
        System.out.println(this.nama + " sehingga kelasnya menjadi " + this.tingkat);
    }

    void gantiNama(String namaBaru){
        this.nama = namaBaru;
    }
}
