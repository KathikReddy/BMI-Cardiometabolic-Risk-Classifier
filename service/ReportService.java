package service;

import model.Patient;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReportService {

    public void saveReport(
            Patient patient,
            double bmi,
            String category,
            String waistRisk,
            String overallRisk,
            String recommendation,
            String healthTip,
            double idealMin,
            double idealMax) {

        try {

            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

            String date =
                    LocalDateTime.now().format(formatter);

            FileWriter writer = new FileWriter(
                    patient.getName() + "_HealthReport.txt");

            writer.write("=========================================\n");
            writer.write("      BMI & CARDIOMETABOLIC REPORT\n");
            writer.write("=========================================\n\n");

            writer.write("Generated On : " + date + "\n\n");

            writer.write("PATIENT DETAILS\n");
            writer.write("-----------------------------------------\n");

            writer.write("Name      : " + patient.getName() + "\n");
            writer.write("Age       : " + patient.getAge() + "\n");
            writer.write("Gender    : " + patient.getGender() + "\n\n");

            writer.write("BODY MEASUREMENTS\n");
            writer.write("-----------------------------------------\n");

            writer.write("Height    : " + patient.getHeight() + " cm\n");
            writer.write("Weight    : " + patient.getWeight() + " kg\n");
            writer.write("Waist     : " + patient.getWaist() + " cm\n\n");

            writer.write("BMI ANALYSIS\n");
            writer.write("-----------------------------------------\n");

            writer.write(String.format("BMI            : %.2f%n", bmi));
            writer.write("BMI Category   : " + category + "\n");
            writer.write("Waist Risk     : " + waistRisk + "\n");
            writer.write("Overall Risk   : " + overallRisk + "\n");

            writer.write(String.format(
                    "Ideal Weight   : %.2f kg - %.2f kg%n%n",
                    idealMin,
                    idealMax));

            writer.write("HEALTH TIP\n");
            writer.write("-----------------------------------------\n");
            writer.write(healthTip + "\n\n");

            writer.write(recommendation);

            writer.write("\n=========================================\n");
            writer.write("Thank you for using our application.\n");
            writer.write("=========================================\n");

            writer.close();

            System.out.println("\n✅ Report Saved Successfully!");
            System.out.println("File Name : "
                    + patient.getName()
                    + "_HealthReport.txt");

        }

        catch (IOException e) {

            System.out.println("Error Saving Report!");

        }

    }

}