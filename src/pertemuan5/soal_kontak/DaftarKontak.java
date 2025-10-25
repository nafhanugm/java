package pertemuan5.soal_kontak;

import java.util.ArrayList;

public class DaftarKontak {
    private ArrayList<Kontak> daftarKontak;

    public DaftarKontak() {
        this.daftarKontak = new ArrayList<Kontak>();
    }

//    tambahKontak(Kontak kontak)
//    Method tampilkanSemuaKontak()
//    Method cariKontak(String nama)

    public void tambahKontak(Kontak kontakBaru){
        daftarKontak.add(kontakBaru);
    }

    public void tampilkanSemuaKontak(){
        System.out.println("=================Daftar Kontak=================");
        daftarKontak.forEach(
                kontak -> {
                    System.out.println(kontak);
                }
        );
        System.out.println("=================Tutup Kontak=================");
    }

    public void cariKontak(String nama){
        daftarKontak.forEach(
                kontak -> {
                    if (nama.equals(kontak.getNama())){
                        System.out.println("Kontak ditemukan");
                        System.out.println(kontak);
                    }
                }
        );
    }
}
