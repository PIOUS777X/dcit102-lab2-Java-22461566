// Name: Hafiz Alhassan | Student ID: 22461566 //

import java.util.ArrayList;

public class HospitalBillingManager {
    public static void main(String[] args) {
        ArrayList<MedicalService> services = new ArrayList<>();
        services.add(new LaboratoryService("LAB001", "Ama Mensah", "2026-12-28", 3, 50));
        services.add(new LaboratoryService("LAB002", "Kofi Boateng", "2026-12-28", 5, 40));
        services.add(new ImagingService("IMG001", "Efua Asante", "2026-12-29", "CT", 800, 150));
        services.add(new ImagingService("IMG002", "Yaw Darko", "2026-12-29", "MRI", 1500, 200));
        services.add(new ConsultationService("CON001", "Akosua Owusu", "2026-12-30", "Cardiology", 200, 150));
        services.add(new ConsultationService("CON002", "Kwame Ofori", "2026-12-30", "Neurology", 250, 180));

        double total = 0;
        MedicalService mostExpensive = services.get(0);
        for (MedicalService service : services) {
            service.displayServiceDetails();
            double charge = service.calculateCharge();
            System.out.printf("Charge: GHS %.2f%n%n", charge);
            total += charge;
            if (charge > mostExpensive.calculateCharge()) {
                mostExpensive = service;
            }
        }

        System.out.printf("Total amount payable: GHS %.2f%n%n", total);
        System.out.println("Most expensive service:");
        mostExpensive.displayServiceDetails();
        System.out.printf("Charge: GHS %.2f%n", mostExpensive.calculateCharge());
    }
}
