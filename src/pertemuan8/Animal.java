package pertemuan8;

public class Animal {
    protected String nama;
    protected int umur;

    public Animal(String nama, int umur) {
        this.nama = "Animal: " + nama;
        this.umur = umur;
    }

    public void makan() {
        System.out.println(this.nama + " sedang makan");
    }

    public void tidur() {
        System.out.println(this.nama + " sedang tidur");
    }

    public void info() {
        System.out.println("Nama: " + this.nama);
        System.out.println("Umur: " + this.umur + " tahun");
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public int getUmur() {
        return umur;
    }

    public void setUmur(int umur) {
        this.umur = umur;
    }

    @Override
    public String toString() {
        return "Animal{" +
                "nama='" + nama + '\'' +
                ", umur=" + umur +
                '}';
    }
}
