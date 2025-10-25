package pertemuan21;

public class Main {
    public static void main(String[] args) {
//        PrinterBiasa printerBiasa1 = new PrinterBiasa();
//        printerBiasa1.print("Guru A: Dokumen 1");
//        printerBiasa1.showStatus();
//
//        PrinterBiasa printerBiasa2 = new PrinterBiasa();
//        printerBiasa2.print("Guru B: Dokumen 2");
//        printerBiasa2.showStatus();

//        PrinterSekolah printerSekolah1 = new PrinterSekolah();
//        System.out.println(PrinterSekolah.getInstace());
//        Kotak isi maksimal 1 bola
//        masukin bola merah ke kotak
//        kotak isi bola merah
//        masukin bola biru ke kotak
//        kotak isi bola biru, merahnya dikeluarin
//        Kalau pake singleton
//        kotak kosong maksimal 1 bola
//        masukin 1 bola merah ke kotak
//        kotak cek di dalem kotak ada bolanya ngga, kalo ada berarti jangan masukin bola baru, kalo ngga ada masukin bolanya
//        kotak isinya 1 bola merah
//        masukin 1 bola biru ke kotak
//        bola birunya ngga dikasih dia ngasihnya bola merah
//        try {
//            Thread.sleep(5000);
//        }catch (Exception e) {
//
//        }
//        System.out.println(PrinterSekolah.getInstace());

//        disini nilai instance = new PrinterSekolah()
//        PrinterSekolah.getInstace();


        PrinterSekolah printer1 = PrinterSekolah.getInstace();
        PrinterSekolah printer2 = PrinterSekolah.getInstace();
        PrinterSekolah printer3 = PrinterSekolah.getInstace();

        System.out.println("Printer1 == Printer2: " + (printer1 == printer2)); // true
        System.out.println("Printer2 == Printer3: " + (printer2 == printer3)); // true

        // Semua menggunakan printer yang sama
        printer1.print("Tugas Matematika - Andi");
        printer2.print("Laporan Fisika - Budi");
        printer3.print("Essay Bahasa - Citra");

        printer1.showStatus(); // Akan menunjukkan status yang sama


    }
}
