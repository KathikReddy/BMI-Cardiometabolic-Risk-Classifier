package app;

import java.util.InputMismatchException;
import java.util.Scanner;

import model.Patient;
import service.BMIService;
import service.RecommendationService;
import service.ReportService;
import service.RiskService;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        BMIService bmiService = new BMIService();
        RiskService riskService = new RiskService();
        RecommendationService recommendationService = new RecommendationService();
        ReportService reportService = new ReportService();

        int menuChoice = 0;

        do {

            System.out.println("\n==========================================");
            System.out.println(" BMI & Cardiometabolic Risk Classifier");
            System.out.println("==========================================");
            System.out.println("1. Calculate BMI");
            System.out.println("2. BMI Reference");
            System.out.println("3. About Project");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            try {

                menuChoice = sc.nextInt();
                sc.nextLine();

            } catch (InputMismatchException e) {

                System.out.println("Invalid choice!");
                sc.nextLine();
                continue;
            }

            switch (menuChoice) {

                case 1:

                    System.out.println("\n========== PATIENT DETAILS ==========\n");

                    System.out.print("Enter Name : ");
                    String name = sc.nextLine();

                    int age = 0;

                    while (true) {

                        try {

                            System.out.print("Enter Age : ");
                            age = sc.nextInt();

                            if (age <= 0) {
                                System.out.println("Age must be greater than 0.");
                                continue;
                            }

                            break;

                        } catch (InputMismatchException e) {

                            System.out.println("Enter numbers only.");
                            sc.nextLine();

                        }

                    }

                    sc.nextLine();

                    String gender;

                    while (true) {

                        System.out.print("Enter Gender (Male/Female): ");
                        gender = sc.nextLine();

                        if (gender.equalsIgnoreCase("Male")
                                || gender.equalsIgnoreCase("Female"))
                            break;

                        System.out.println("Invalid Gender!");

                    }

                    double height = 0;

                    while (true) {

                        try {

                            System.out.print("Enter Height (cm): ");
                            height = sc.nextDouble();

                            if (height <= 0) {
                                System.out.println("Height must be greater than 0.");
                                continue;
                            }

                            break;

                        } catch (InputMismatchException e) {

                            System.out.println("Enter numbers only.");
                            sc.nextLine();

                        }

                    }

                    double weight = 0;

                    while (true) {

                        try {

                            System.out.print("Enter Weight (kg): ");
                            weight = sc.nextDouble();

                            if (weight <= 0) {
                                System.out.println("Weight must be greater than 0.");
                                continue;
                            }

                            break;

                        } catch (InputMismatchException e) {

                            System.out.println("Enter numbers only.");
                            sc.nextLine();

                        }

                    }

                    double waist = 0;

                    while (true) {

                        try {

                            System.out.print("Enter Waist Circumference (cm): ");
                            waist = sc.nextDouble();

                            if (waist <= 0) {
                                System.out.println("Waist must be greater than 0.");
                                continue;
                            }

                            break;

                        } catch (InputMismatchException e) {

                            System.out.println("Enter numbers only.");
                            sc.nextLine();

                        }

                    }

                    int population;

                    while (true) {

                        System.out.println("\nSelect Population");
                        System.out.println("1. WHO");
                        System.out.println("2. Asian");
                        System.out.print("Enter Choice : ");

                        population = sc.nextInt();

                        if (population == 1 || population == 2)
                            break;

                        System.out.println("Invalid Choice!");

                    }

                    sc.nextLine();

                    Patient patient = new Patient(
                            name,
                            age,
                            gender,
                            height,
                            weight,
                            waist);

                    double bmi =
                            bmiService.calculateBMI(
                                    patient.getHeight(),
                                    patient.getWeight());

                    String category =
                            bmiService.getCategory(
                                    bmi,
                                    population);

                    String bmiStatus =
                            bmiService.bmiStatus(bmi);

                    String waistRisk =
                            riskService.waistRisk(
                                    patient.getGender(),
                                    patient.getWaist());
                                                        String overallRisk =
                            riskService.overallRisk(
                                    category,
                                    waistRisk);

                    int riskScore =
                            riskService.riskScore(
                                    overallRisk);

                    String healthTip =
                            riskService.healthTip(
                                    category);

                    String recommendation =
                            recommendationService.recommendation(
                                    overallRisk);

                    double idealMin =
                            bmiService.idealMinWeight(
                                    patient.getHeight());

                    double idealMax =
                            bmiService.idealMaxWeight(
                                    patient.getHeight());

                    System.out.println("\n=========================================");
                    System.out.println("              HEALTH REPORT");
                    System.out.println("=========================================");

                    System.out.println("\nPATIENT DETAILS");
                    System.out.println("-----------------------------------------");
                    System.out.println("Name           : " + patient.getName());
                    System.out.println("Age            : " + patient.getAge());
                    System.out.println("Gender         : " + patient.getGender());

                    System.out.println("\nBODY MEASUREMENTS");
                    System.out.println("-----------------------------------------");
                    System.out.println("Height         : " + patient.getHeight() + " cm");
                    System.out.println("Weight         : " + patient.getWeight() + " kg");
                    System.out.println("Waist          : " + patient.getWaist() + " cm");

                    System.out.println("\nBMI ANALYSIS");
                    System.out.println("-----------------------------------------");
                    System.out.printf("BMI            : %.2f%n", bmi);
                    System.out.println("BMI Status     : " + bmiStatus);
                    System.out.println("BMI Category   : " + category);
                    System.out.println("Waist Risk     : " + waistRisk);
                    System.out.println("Overall Risk   : " + overallRisk);
                    System.out.println("Risk Score     : " + riskScore + "/4");

                    System.out.printf("Ideal Weight   : %.2f kg - %.2f kg%n",
                            idealMin,
                            idealMax);

                    System.out.println("\nHEALTH TIP");
                    System.out.println("-----------------------------------------");
                    System.out.println(healthTip);

                    System.out.println("\n" + recommendation);

                    System.out.print("\nSave report to file? (Y/N): ");

                    char save = sc.next().charAt(0);
                    sc.nextLine();

                    if (save == 'Y' || save == 'y') {

                        reportService.saveReport(
                                patient,
                                bmi,
                                category,
                                waistRisk,
                                overallRisk,
                                recommendation,
                                healthTip,
                                idealMin,
                                idealMax);

                    }

                    break;
                                    case 2:

                    System.out.println("\n=========================================");
                    System.out.println("           BMI REFERENCE TABLE");
                    System.out.println("=========================================");

                    System.out.println("\nWHO BMI Classification");
                    System.out.println("-----------------------------------------");
                    System.out.println("Below 18.5        : Underweight");
                    System.out.println("18.5 - 24.9       : Normal");
                    System.out.println("25.0 - 29.9       : Overweight");
                    System.out.println("30.0 and above    : Obese");

                    System.out.println("\nAsian BMI Classification");
                    System.out.println("-----------------------------------------");
                    System.out.println("Below 18.5        : Underweight");
                    System.out.println("18.5 - 22.9       : Normal");
                    System.out.println("23.0 - 24.9       : Overweight (At Risk)");
                    System.out.println("25.0 - 29.9       : Obese I");
                    System.out.println("30.0 and above    : Obese II");

                    System.out.println("\nWaist Risk");
                    System.out.println("-----------------------------------------");
                    System.out.println("Male   : >= 90 cm");
                    System.out.println("Female : >= 80 cm");

                    break;

                case 3:

                    System.out.println("\n=========================================");
                    System.out.println("             ABOUT PROJECT");
                    System.out.println("=========================================");

                    System.out.println("Project Name : BMI & Cardiometabolic Risk Classifier");
                    System.out.println("Language     : Java");
                    System.out.println("Version      : 2.0");

                    System.out.println("\nFeatures");
                    System.out.println("-----------------------------------------");
                    System.out.println("✔ BMI Calculation");
                    System.out.println("✔ WHO & Asian BMI Classification");
                    System.out.println("✔ Waist Circumference Risk");
                    System.out.println("✔ Cardiometabolic Risk Assessment");
                    System.out.println("✔ Ideal Weight Range");
                    System.out.println("✔ Personalized Health Tips");
                    System.out.println("✔ Professional Recommendations");
                    System.out.println("✔ Save Report to File");

                    System.out.println("\nJava Concepts Used");
                    System.out.println("-----------------------------------------");
                    System.out.println("✔ Classes & Objects");
                    System.out.println("✔ Constructors");
                    System.out.println("✔ Encapsulation");
                    System.out.println("✔ Packages");
                    System.out.println("✔ Methods");
                    System.out.println("✔ if-else");
                    System.out.println("✔ switch");
                    System.out.println("✔ Loops");
                    System.out.println("✔ Exception Handling");
                    System.out.println("✔ File Handling");
                    System.out.println("✔ OOP");

                    break;

                case 4:

                    System.out.println("\nThank you for using BMI & Cardiometabolic Risk Classifier.");
                    break;

                default:

                    System.out.println("\nInvalid Menu Choice!");

               }
                    } while (menuChoice != 4);

        System.out.println("\n=========================================");
        System.out.println("Thank you for using our application.");
        System.out.println("Stay Healthy! 😊");
        System.out.println("=========================================");

        sc.close();
    }
}