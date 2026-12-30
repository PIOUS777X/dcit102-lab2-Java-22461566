// Name: Hafiz Alhassan | Student ID: 22461566

public abstract class MedicalService {
    protected String serviceCode;
    protected String patientName;
    protected String serviceDate;

    public MedicalService(String serviceCode, String patientName, String serviceDate) {
        this.serviceCode = serviceCode;
        this.patientName = patientName;
        this.serviceDate = serviceDate;
    }

    public abstract double calculateCharge();

    public void displayServiceDetails() {
        System.out.println("Code: " + serviceCode + " | Patient: " + patientName
                + " | Date: " + serviceDate);
    }
}
