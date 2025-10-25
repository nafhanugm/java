package pertemuan16;

public abstract class Shape {
    protected String color;

    public Shape(String color) {
        this.color = color;
    }

//    method yang sama di semua anak
    public void displayInfo(){
        System.out.println("Bangun datar ini punya warna: " + this.color);
    }

//    method yang di setiap anak beda-beda
    public abstract double hitungLuas();

    public abstract double hitungKeliling();
}