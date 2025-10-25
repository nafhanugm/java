package pertemuan3;

import java.util.ArrayList;

public class Mobil {
    private String merk, warna;
    ArrayList<Ban> slotBan;

    public Mobil(String merk, String warna) {
        this.merk = merk;
        this.warna = warna;
        slotBan = new ArrayList<>();
    }

    public String getMerk() {
        return merk;
    }

    public void setMerk(String merk) {
        this.merk = merk;
    }

    public String getWarna() {
        return warna;
    }

    public void setWarna(String warna) {
        this.warna = warna;
    }

    @Override
    public String toString() {
        return "Mobil{" +
                "merk='" + merk + '\'' +
                ", warna='" + warna + '\'' +
                '}';
    }

}

