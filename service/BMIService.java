package service;

public class BMIService {

    // Calculate BMI
    public double calculateBMI(double height, double weight) {

        double heightMeter = height / 100.0;
        return weight / (heightMeter * heightMeter);
    }

    // BMI Category
    public String getCategory(double bmi, int population) {

        if (population == 1) {

            // WHO Standard
            if (bmi < 18.5)
                return "Underweight";
            else if (bmi < 25)
                return "Normal";
            else if (bmi < 30)
                return "Overweight";
            else
                return "Obese";

        } else {

            // Asian Standard
            if (bmi < 18.5)
                return "Underweight";
            else if (bmi < 23)
                return "Normal";
            else if (bmi < 25)
                return "Overweight (At Risk)";
            else if (bmi < 30)
                return "Obese I";
            else
                return "Obese II";
        }
    }

    // Ideal Minimum Weight
    public double idealMinWeight(double height) {

        double h = height / 100.0;
        return 18.5 * h * h;
    }

    // Ideal Maximum Weight
    public double idealMaxWeight(double height) {

        double h = height / 100.0;
        return 24.9 * h * h;
    }

    // BMI Status
    public String bmiStatus(double bmi) {

        if (bmi < 18.5)
            return "Below Healthy Range";

        if (bmi < 25)
            return "Healthy Range";

        if (bmi < 30)
            return "Above Healthy Range";

        return "High Health Risk";
    }
}