public class HealthService {

    // ---- Konverze jednotek ----
    public static double lbsToKg(double lbs) {
        return lbs * 0.45359237;
    }

    public static double inchToMeters(double inch) {
        return inch * 0.0254;
    }

    public static double cmToMeters(double cm) {
        return cm / 100.0;
    }


    public static double bmi(double weightKg, double heightM) {
        return weightKg / (heightM * heightM);
    }

    public static String bmiCategory(double bmi) {
        if (bmi < 18.5) return "Underweight";
        if (bmi < 25.0) return "Normal weight";
        if (bmi < 30.0) return "Overweight";
        return "Obesity";
    }

    public static double maximumHeartRate(int ageYears) {
        return 206.3 - (0.711 * ageYears);
    }
}

