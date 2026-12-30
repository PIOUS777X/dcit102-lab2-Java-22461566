// Name: Hafiz Alhassan | Student ID: 22461566 //

public class ImagingService extends MedicalService {
    private String scanType;
    private double baseCharge;
    private double contrastFee;

    public ImagingService(String serviceCode, String patientName, String serviceDate,
                          String scanType, double baseCharge, double contrastFee) {
        super(serviceCode, patientName, serviceDate);
        this.scanType = scanType;
        this.baseCharge = baseCharge;
        this.contrastFee = contrastFee;
    }

    @Override
    public double calculateCharge() {
        return baseCharge + contrastFee;
    }

    @Override
    public void displayServiceDetails() {
        super.displayServiceDetails();
        System.out.println("Scan type: " + scanType);
    }
}
