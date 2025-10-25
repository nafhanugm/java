package pertemuan8;

public class Cat extends Animal{
    String rambut;

    public Cat(String nama, int umur, String rambut) {
        super(nama, umur);
        this.rambut = rambut;
    }

    public void mengeong(){
        System.out.println(this.nama + " mengeong meong meong");
    }
}
