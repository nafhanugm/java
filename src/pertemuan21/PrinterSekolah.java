package pertemuan21;

public class PrinterSekolah {
    private static PrinterSekolah instace = null;

    private String status = "Ready";
    private int documentsInQueue = 0;

    private PrinterSekolah(){
        System.out.println("Printer Dinyalakan");
    }

    public static PrinterSekolah getInstace(){
        if (instace == null){
            instace = new PrinterSekolah();
        }
        return instace;
    }

    public void print(String document) {
        documentsInQueue++;
        System.out.println("Printing: " + document + " (Queue: " + documentsInQueue + ")");
        status = "Printing...";

        // Simulasi printing selesai
        try {
            Thread.sleep(1000); // Delay 1 detik
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        documentsInQueue--;
        if (documentsInQueue == 0) {
            status = "Ready";
        }
    }

    public void showStatus() {
        System.out.println("Printer Status: " + status + ", Documents in queue: " + documentsInQueue);
    }

    public String getStatus() {
        return status;
    }

}
