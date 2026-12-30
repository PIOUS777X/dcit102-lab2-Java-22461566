// Name: Hafiz Alhassan | Student ID: 22461566 //

public class HospitalEquipmentApp {
    public static void main(String[] args) {
        MedicalEquipment[] equipment = {
            new PatientMonitor("PM001", "IntelliVue", "Philips", 25000, 6, true),
            new PatientMonitor("PM002", "CARESCAPE", "GE", 30000, 8, false),
            new DiagnosticScanner("DS001", "SOMATOM", "Siemens", 500000, "CT", 30),
            new DiagnosticScanner("DS002", "SIGNA", "GE", 900000, "MRI", 60)
        };

        double total = 0;
        for (MedicalEquipment item : equipment) {
            item.displayEquipmentDetails();
            System.out.printf("Value after 3 years: GHS %.2f%n%n", item.calculateDepreciatedValue(3));
            total += item.getPurchasePrice();
        }
        System.out.printf("Total purchase value: GHS %.2f%n", total);

        System.out.printf("PM001 after 0 years: GHS %.2f%n", equipment[0].calculateDepreciatedValue(0));
        try {
            equipment[0].calculateDepreciatedValue(-1);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            new MedicalEquipment("X001", "Test", "Test", 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}
