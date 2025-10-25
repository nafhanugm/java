package pertemuan5;

public class Main {
    public static void main(String[] args) {
        Bank bank1 = new Bank("BRI", "Leo");

        Rekening rekening1 = new Rekening(1000000, "ABC123", bank1);

        System.out.println("Jumlah saldo awal: " + rekening1.getJumlahSaldo());

        rekening1.ambilUang(500000);

        System.out.println("Jumlah saldonya jadi: " + rekening1.getJumlahSaldo());

        rekening1.ambilUang(5000000);

        System.out.println("Jumlah saldonya jadi: " + rekening1.getJumlahSaldo());
    }
}
