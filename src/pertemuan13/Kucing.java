package pertemuan13;

public class Kucing extends Animal {
    String warna;

    static int jumlahKucing = 0;

    public Kucing(String name, String warna) {
        super(name);
        this.warna = warna;
        jumlahKucing += 1;
    }

    public void mengeluarkanSuara(){
        System.out.println("Meow");
    }

    public void tampilkanKalungLeher(){
        System.out.println("Nama kucing: " + this.name);
    }

    public static void tampilkanTempatPenampunganHewan(){
        System.out.println(tempatPenampungan);
    }
}
