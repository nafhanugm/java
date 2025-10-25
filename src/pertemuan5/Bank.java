package pertemuan5;

public class Bank {
    private String namaBank, direktur;

    public Bank(String namaBank, String direktur) {
        this.namaBank = namaBank;
        this.direktur = direktur;
    }

    public String getNamaBank() {
        return namaBank;
    }

    public void setNamaBank(String namaBank) {
        this.namaBank = namaBank;
    }

    public String getDirektur() {
        return direktur;
    }

    public void setDirektur(String direktur) {
        this.direktur = direktur;
    }
}
