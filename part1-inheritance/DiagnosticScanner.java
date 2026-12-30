// Name: Hafiz Alhassan | Student ID: 22461566 //

public class DiagnosticScanner extends MedicalEquipment {
    private String scanningType;
    private int maximumScanDuration;

    public DiagnosticScanner(String equipmentId, String equipmentName, String manufacturer,
                             double purchasePrice, String scanningType, int maximumScanDuration) {
        super(equipmentId, equipmentName, manufacturer, purchasePrice);
        this.scanningType = scanningType;
        this.maximumScanDuration = maximumScanDuration;
    }

    @Override
    public void displayEquipmentDetails() {
        super.displayEquipmentDetails();
        System.out.println("Scanning type: " + scanningType);
        System.out.println("Maximum scan duration: " + maximumScanDuration + " minutes");
    }
}
