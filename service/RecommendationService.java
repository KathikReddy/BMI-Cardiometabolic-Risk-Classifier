package service;

public class RecommendationService {

    public String recommendation(String risk) {

        switch (risk) {

            case "Low":
                return """
=====================================
RECOMMENDATION
=====================================

✔ Maintain a healthy lifestyle.
✔ Continue regular exercise.
✔ Eat a balanced diet.
✔ Drink plenty of water.
✔ Schedule yearly health checkups.
""";

            case "Moderate":
                return """
=====================================
RECOMMENDATION
=====================================

✔ Exercise at least 30 minutes daily.
✔ Reduce sugary foods.
✔ Increase fruits and vegetables.
✔ Monitor your BMI monthly.
✔ Recheck after 3 months.
""";

            case "High":
                return """
=====================================
RECOMMENDATION
=====================================

✔ Consult a physician.
✔ Follow a structured diet plan.
✔ Exercise under professional guidance.
✔ Monitor blood pressure regularly.
✔ Recheck after 1 month.
""";

            default:
                return """
=====================================
RECOMMENDATION
=====================================

✔ Immediate medical evaluation is recommended.
✔ Follow your doctor's advice.
✔ Strictly follow a healthy diet.
✔ Monitor blood sugar and cholesterol.
✔ Attend regular follow-up appointments.
""";
        }
    }
}