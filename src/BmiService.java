public class BmiService {
    public int calculate(int weightKg, double growthM) {
        double bmi = weightKg / (growthM * growthM);
        return (int) bmi;
    }
}
