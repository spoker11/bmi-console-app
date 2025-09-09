import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("What's your name?");
        String name = sc.nextLine().trim();

        System.out.println("What's your age?");
        int age = Integer.parseInt(sc.nextLine().trim());

        System.out.println("Choose units: (1) Metric (kg/cm), (2) Imperial (lbs/inches)");
        String choice = sc.nextLine().trim();

        double weightKg;
        double heightM;

        if (choice.equals("2")) {
            // Imperial input
            System.out.println("What's your weight (lbs)?");
            double weightLbs = Double.parseDouble(sc.nextLine().trim().replace(',', '.'));
            weightKg = HealthService.lbsToKg(weightLbs);

            System.out.println("What's your height (inches)?");
            double heightIn = Double.parseDouble(sc.nextLine().trim().replace(',', '.'));
            heightM = HealthService.inchToMeters(heightIn);

        } else {
            // Metric input
            System.out.println("What's your weight (kg)?");
            double weightMetric = Double.parseDouble(sc.nextLine().trim().replace(',', '.'));
            weightKg = weightMetric;

            System.out.println("What's your height (cm)?");
            double heightCm = Double.parseDouble(sc.nextLine().trim().replace(',', '.'));
            heightM = HealthService.cmToMeters(heightCm);
        }

        Person person = new Person(name, age, weightKg, heightM);

        double bmi = HealthService.bmi(person.getWeight(), person.getHeight());
        String category = HealthService.bmiCategory(bmi);
        double mhr = HealthService.maximumHeartRate(person.getAge());

        System.out.println(
                person.getName() + ", BMI: " + String.format("%.1f", bmi) +
                        " (" + category + "), maximum heart rate: " +
                        String.format("%.1f", mhr)
        );
    }
}




