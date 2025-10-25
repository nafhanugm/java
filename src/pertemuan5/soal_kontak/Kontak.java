package pertemuan5.soal_kontak;

public class Kontak {
//    nama (String)
//    nomorTelepon (String)
//    email (String)
//    alamat (String)
    private String nama, nomorTelepon, email, alamat;

    public Kontak(String nama, String nomorTelepon, String email, String alamat) {
        this.nama = nama;
        this.nomorTelepon = nomorTelepon;
        this.email = email;
        this.alamat = alamat;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getNomorTelepon() {
        return nomorTelepon;
    }

    public void setNomorTelepon(String nomorTelepon) {
        this.nomorTelepon = nomorTelepon;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }

    public void tampilkanInfo(){
        System.out.println("Nama: " + this.nama);
        System.out.printf("Nomor Telepon: %s \n", this.nomorTelepon);
        System.out.println("Email: " + this.email);
        System.out.println("Alamat: " + this.alamat);
    }

    public void updateNomorTelepon(String nomorBaru){
        this.nomorTelepon = nomorBaru;
    }

    @Override
    public String toString() {
        return "Kontak{" +
                "nama='" + nama + '\'' +
                ", nomorTelepon='" + nomorTelepon + '\'' +
                ", email='" + email + '\'' +
                ", alamat='" + alamat + '\'' +
                '}';
    }
}
