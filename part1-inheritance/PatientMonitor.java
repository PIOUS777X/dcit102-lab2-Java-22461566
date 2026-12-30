// Name: Hafiz Alhassan | Student ID: 22461566 //

public class PatientMonitor extends MedicalEquipment {
    private int numberOfChannels;
    private boolean portable;

    public PatientMonitor(String equipmentId, String equipmentName, String manufacturer,
                          double purchasePrice, int numberOfChannels, boolean portable) {
        super(equipmentId, equipmentName, manufacturer, purchasePrice);
        this.numberOfChannels = numberOfChannels;
        this.portable = portable;
    }

    @Override
    public void displayEquipmentDetails() {
        super.displayEquipmentDetails();
        System.out.println("Channels: " + numberOfChannels);
        System.out.println("Portable: " + (portable ? "Yes" : "No"));
    }
}
