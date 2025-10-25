package pertemuan3;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Mobil> garasi = new ArrayList<Mobil>();

        Mobil mobil1 = new Mobil("Toyota", "Putih");
        Mobil mobil2 = new Mobil("Honda", "Hitam");

        garasi.add(mobil1);
        garasi.add(mobil2);

//        mobil1.gantiWarna("Hijau");

        mobil1.setWarna("merah");

        System.out.println(mobil1.getWarna());
        Ban ban1 = new Ban();

        mobil1.slotBan.add(ban1);

//        System.out.println(mobil1.merk);

//        garasi.forEach(
//                mobil -> {
//                    if (mobil.merk.equals("Toyota")) {
//                        System.out.println(mobil);
//                    }
//                }
//        );

//        0, 1, 2, 3, 4
//        System.out.println(garasi.get(0));
//        System.out.println(garasi.get(1).merk);

//        System.out.println(garasi.size());
//
//        garasi.remove(mobil2);
//        garasi.remove(0);
//
//        System.out.println(garasi.size());
//
//        garasi.clear();
//
//        System.out.println(garasi.size());

    }
}
