package service;

public class RiskService {

    // Waist Risk
    public String waistRisk(String gender, double waist) {

        if (gender.equalsIgnoreCase("Male")) {

            return (waist >= 90) ? "High" : "Low";

        } else {

            return (waist >= 80) ? "High" : "Low";
        }
    }

    // Overall Cardiometabolic Risk
    public String overallRisk(String bmiCategory, String waistRisk) {

        if (bmiCategory.contains("Obese"))
            return "Very High";

        if (bmiCategory.contains("Overweight") && waistRisk.equals("High"))
            return "High";

        if (bmiCategory.contains("Overweight") || waistRisk.equals("High"))
            return "Moderate";

        return "Low";
    }

    // Risk Score (1-4)
    public int riskScore(String risk) {

        switch (risk) {

            case "Low":
                return 1;

            case "Moderate":
                return 2;

            case "High":
                return 3;

            default:
                return 4;
        }
    }

    // Health Tips
    public String healthTip(String category) {

        switch (category) {

            case "Underweight":
                return """
• Eat nutritious, calorie-rich foods.
• Increase protein intake.
• Consult a dietitian if needed.
""";

            case "Normal":
                return """
• Maintain a balanced diet.
• Exercise regularly.
• Continue annual health checkups.
""";

            case "Overweight":
            case "Overweight (At Risk)":
                return """
• Exercise at least 30 minutes daily.
• Reduce sugary foods.
• Eat more fruits and vegetables.
""";

            default:
                return """
• Consult a doctor.
• Follow a structured weight-loss plan.
• Monitor blood pressure and blood sugar.
""";
        }
    }
}