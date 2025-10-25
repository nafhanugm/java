package pertemuan8;

public class Dog extends Animal{
    String jenis;

    public Dog(String nama, int umur, String jenis) {
        super(nama, umur);
        this.jenis = jenis;
    }

    public void menggonggong(){
        System.out.println(this.nama + " menggonggong guk guk guk");
    }

    public void namaParent(){
        System.out.println("Nama dari parent: " + super.getNama());
    }
}
