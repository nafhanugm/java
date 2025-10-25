package pertemuan21;

public class PrinterBiasa {
    private String status = "Ready";
    private int documentsInQueue = 0;

    public void print(String document) {
        System.out.println("Printing: " + document);
        documentsInQueue++;
    }

    public void showStatus() {
        System.out.println("Status: " + status + ", Queue: " + documentsInQueue);
    }
}
