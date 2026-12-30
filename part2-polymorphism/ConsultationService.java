// Name: Hafiz Alhassan | Student ID: 22461566

public class ConsultationService extends MedicalService {
    private String consultationType;
    private double consultationFee;
    private double specialistFee;

    public ConsultationService(String serviceCode, String patientName, String serviceDate,
                               String consultationType, double consultationFee, double specialistFee) {
        super(serviceCode, patientName, serviceDate);
        this.consultationType = consultationType;
        this.consultationFee = consultationFee;
        this.specialistFee = specialistFee;
    }

    @Override
    public double calculateCharge() {
        return consultationFee + specialistFee;
    }

    @Override
    public void displayServiceDetails() {
        super.displayServiceDetails();
        System.out.println("Consultation type: " + consultationType);
    }
}
