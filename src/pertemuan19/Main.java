package pertemuan19;

public class Main {
    public static void main(String[] args) {
        AdvanceCircle ac = new AdvanceCircle(30,10, 10, "blue");
        ac.draw();
        System.out.println(ac.calculateArea());
    }
}
