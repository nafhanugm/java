package pertemuan5;

public class Rekening {
    private int jumlahSaldo;
    private String noRek;
    private Bank bank;

    public Rekening(int jumlahSaldo, String noRek, Bank bank) {
        this.jumlahSaldo = jumlahSaldo;
        this.noRek = noRek;
        this.bank = bank;
    }

    public int getJumlahSaldo() {
        return jumlahSaldo;
    }

    public void setJumlahSaldo(int jumlahSaldo) {
        this.jumlahSaldo = jumlahSaldo;
    }

    public void ambilUang(int uangYangDiambil){
        if (uangYangDiambil > this.jumlahSaldo){
            System.out.println("Saldo tidak mencukupi");
        } else {
            this.jumlahSaldo = this.jumlahSaldo - uangYangDiambil;
        }
    }

    public String getNoRek() {
        return noRek;
    }

    public void setNoRek(String noRek) {
        this.noRek = noRek;
    }

    public Bank getBank() {
        return bank;
    }

    public void setBank(Bank bank) {
        this.bank = bank;
    }
}
